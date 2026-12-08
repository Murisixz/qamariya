// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.data

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import io.github.qamariya.format.Issue
import io.github.qamariya.format.QBookParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.IOException
import java.util.zip.ZipFile

/** Reads files of an extracted package from disk, refusing anything outside its folder. */
class DirSource(private val dir: File) : io.github.qamariya.format.PackageSource {
    private val root = dir.canonicalFile
    fun file(path: String): File? {
        if (!QBookParser.safePath(path)) return null
        val f = File(root, path).canonicalFile
        return if (f.path.startsWith(root.path + File.separator) && f.isFile) f else null
    }
    override fun readText(path: String): String? = file(path)?.readText(Charsets.UTF_8)
    override fun exists(path: String): Boolean = file(path) != null
}

class ImportException(message: String, val issues: List<Issue> = emptyList()) : Exception(message)

data class ImportResult(val bookId: String, val title: String, val warnings: List<Issue>, val replacedVersion: String?)

/**
 * Imports a `.qbook` (ZIP) or a bare `book.json` into private storage:
 * copy → inspect → extract safely to a staging folder → parse and validate → swap into place.
 */
class BookImporter(private val context: Context, private val files: BookFiles) {

    suspend fun import(uri: Uri, onProgress: (Float) -> Unit = {}): Staged = withContext(Dispatchers.IO) {
        val tmp = File(context.cacheDir, "incoming-${System.nanoTime()}")
        try {
            val total = querySize(uri)
            context.contentResolver.openInputStream(uri)?.use { input ->
                tmp.outputStream().use { out ->
                    val buf = ByteArray(1 shl 16)
                    var copied = 0L
                    while (true) {
                        val n = input.read(buf)
                        if (n < 0) break
                        out.write(buf, 0, n)
                        copied += n
                        if (total > 0) onProgress((copied.toFloat() / total * 0.4f).coerceAtMost(0.4f))
                    }
                }
            } ?: throw ImportException("تعذّر فتح الملف المختار.")
            stage(tmp, onProgress)
        } finally {
            tmp.delete()
        }
    }

    /** Result of reading a package into a staging folder; call [BookRepository.commit] to install it. */
    data class Staged(val dir: File, val bookId: String, val title: String, val warnings: List<Issue>, val sizeBytes: Long)

    private fun stage(file: File, onProgress: (Float) -> Unit): Staged {
        val staging = File(files.root, ".staging-${System.nanoTime()}").apply { mkdirs() }
        try {
            val head = file.inputStream().use { s -> ByteArray(8).also { s.read(it) } }
            val isZip = head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte()
            if (isZip) extractZip(file, staging, onProgress)
            else {
                val text = file.readText(Charsets.UTF_8).trimStart('﻿', ' ', '\n', '\r', '\t')
                if (!text.startsWith("{")) throw ImportException("هذا الملف ليس حزمة كتاب. اختر ملفاً بامتداد ‎.qbook")
                File(staging, "book.json").writeText(text)
            }
            val result = QBookParser(DirSource(staging)).parse()
            val book = result.book ?: throw ImportException(result.errors.firstOrNull()?.message ?: "الحزمة غير صالحة.", result.errors)
            if (result.errors.isNotEmpty()) throw ImportException("الحزمة تحتوي على أخطاء: ${result.errors.first().message}", result.errors)
            onProgress(1f)
            return Staged(staging, book.id, book.title, result.warnings, staging.walkTopDown().filter { it.isFile }.sumOf { it.length() })
        } catch (e: Exception) {
            staging.deleteRecursively()
            throw if (e is ImportException) e else ImportException("تعذّر استيراد الكتاب: ${e.message}")
        }
    }

    private fun extractZip(file: File, dest: File, onProgress: (Float) -> Unit) {
        val zip = try { ZipFile(file) } catch (e: IOException) { throw ImportException("ملف مضغوط تالف أو غير مكتمل.") }
        zip.use { z ->
            val entries = z.entries().toList().filter { !it.isDirectory }
            if (entries.size > MAX_ENTRIES) throw ImportException("الحزمة تحتوي على عدد كبير جداً من الملفات.")
            // Accept packages zipped with a wrapping folder (e.g. "MyBook/book.json").
            val manifest = entries.map { it.name.replace('\\', '/') }.filter { it == "book.json" || it.endsWith("/book.json") }
                .minByOrNull { it.count { c -> c == '/' } } ?: throw ImportException("لا يوجد ملف book.json داخل الحزمة.")
            val prefix = manifest.removeSuffix("book.json")
            var totalBytes = 0L
            val root = dest.canonicalFile
            entries.forEachIndexed { i, e ->
                val name = e.name.replace('\\', '/')
                if (!name.startsWith(prefix)) return@forEachIndexed
                val rel = name.removePrefix(prefix)
                if (rel.isEmpty() || rel.startsWith("__MACOSX/") || rel.split('/').any { it == ".." } || rel.startsWith("/")) return@forEachIndexed
                val out = File(root, rel).canonicalFile
                if (!out.path.startsWith(root.path + File.separator)) throw ImportException("الحزمة تحتوي على مسار غير آمن.")
                out.parentFile?.mkdirs()
                z.getInputStream(e).use { input ->
                    out.outputStream().use { o ->
                        val buf = ByteArray(1 shl 16)
                        while (true) {
                            val n = input.read(buf)
                            if (n < 0) break
                            totalBytes += n
                            if (totalBytes > MAX_BYTES) throw ImportException("حجم الحزمة بعد فك الضغط أكبر من المسموح.")
                            o.write(buf, 0, n)
                        }
                    }
                }
                onProgress(0.4f + 0.55f * (i + 1) / entries.size)
            }
        }
    }

    private fun querySize(uri: Uri): Long = try {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.SIZE), null, null, null)?.use { c ->
            if (c.moveToFirst() && !c.isNull(0)) c.getLong(0) else -1L
        } ?: -1L
    } catch (e: Exception) { -1L }

    companion object {
        const val MAX_ENTRIES = 50_000
        const val MAX_BYTES = 4L * 1024 * 1024 * 1024
    }
}

/** Locations of installed books. */
class BookFiles(context: Context) {
    val root: File = File(context.filesDir, "books").apply { mkdirs() }
    fun dir(bookId: String) = File(root, bookId)
    fun cleanupStaging() { root.listFiles()?.filter { it.name.startsWith(".staging-") || it.name.startsWith(".old-") }?.forEach { it.deleteRecursively() } }
}
