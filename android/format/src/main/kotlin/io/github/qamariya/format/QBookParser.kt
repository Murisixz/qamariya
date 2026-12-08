// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.intOrNull

/** Read access to the files of a package (a folder, an extracted ZIP, or test fixtures). */
interface PackageSource {
    fun readText(path: String): String?
    fun exists(path: String): Boolean
}

class ParseResult(val book: Book?, val errors: List<Issue>, val warnings: List<Issue>) {
    val ok: Boolean get() = book != null && errors.isEmpty()
}

/** Thrown for problems that make a package unusable. Message is user-facing Arabic. */
class QBookException(message: String) : Exception(message)

/**
 * Lenient reader for QBook packages. It follows SPEC.md: unknown fields are ignored, broken
 * blocks/questions are skipped with a warning, and only structural problems are errors.
 */
class QBookParser(private val src: PackageSource) {
    private val json = Json { isLenient = true; ignoreUnknownKeys = true; allowTrailingComma = true }
    private val errors = mutableListOf<Issue>()
    private val warnings = mutableListOf<Issue>()
    private val questionIds = HashSet<String>()

    fun parse(): ParseResult {
        val root = try {
            readJson("book.json") as? JsonObject ?: throw QBookException("الملف book.json لا يحتوي على كائن JSON.")
        } catch (e: QBookException) {
            errors += Issue("book.json", e.message ?: "")
            return ParseResult(null, errors, warnings)
        }
        val book = try { parseBook(root) } catch (e: QBookException) {
            errors += Issue("book.json", e.message ?: ""); null
        }
        return ParseResult(book, errors, warnings)
    }

    // ------------------------------------------------------------------ helpers
    private fun readJson(path: String): JsonElement {
        if (!safePath(path)) throw QBookException("مسار غير آمن: $path")
        val text = src.readText(path) ?: throw QBookException("الملف غير موجود في الحزمة: $path")
        return try { json.parseToJsonElement(text.removePrefix("﻿")) } catch (e: Exception) {
            throw QBookException("خطأ في صيغة JSON في الملف $path: ${e.message?.take(160)}")
        }
    }

    private fun warn(where: String, msg: String) { warnings += Issue(where, msg) }

    private fun JsonObject.str(key: String): String? = (this[key] as? JsonPrimitive)?.let { if (it.isString) it.content else it.content.takeIf { c -> c != "null" } }
    private fun JsonObject.int(key: String): Int? = (this[key] as? JsonPrimitive)?.let { it.intOrNull ?: it.doubleOrNull?.toInt() ?: it.content.toIntOrNull() }
    private fun JsonObject.dbl(key: String): Double? = (this[key] as? JsonPrimitive)?.let { it.doubleOrNull ?: it.content.toDoubleOrNull() }
    private fun JsonObject.bool(key: String): Boolean? = (this[key] as? JsonPrimitive)?.let { it.booleanOrNull }
    private fun JsonObject.arr(key: String): JsonArray? = this[key] as? JsonArray
    private fun JsonObject.obj(key: String): JsonObject? = this[key] as? JsonObject
    private fun JsonObject.strings(key: String): List<String> = when (val v = this[key]) {
        is JsonArray -> v.mapNotNull { (it as? JsonPrimitive)?.content }
        is JsonPrimitive -> if (v.isString) listOf(v.content) else emptyList()
        else -> emptyList()
    }
    private fun JsonObject.range(key: String): IntRange? {
        val a = arr(key) ?: return null
        val x = (a.getOrNull(0) as? JsonPrimitive)?.intOrNull
        val y = (a.getOrNull(1) as? JsonPrimitive)?.intOrNull ?: x
        return if (x != null && y != null && x >= 1 && y >= x) x..y else null
    }

    private fun color(s: String?): Long? {
        if (s == null) return null
        val h = s.trim().removePrefix("#")
        return when (h.length) {
            6 -> h.toLongOrNull(16)?.let { 0xFF000000L or it }
            8 -> h.toLongOrNull(16)
            else -> null
        }
    }

    /** Merges `include` files into an object (SPEC §1.1). */
    private fun resolve(obj: JsonObject, where: String, depth: Int = 0): JsonObject {
        val inc = obj.str("include") ?: return obj
        if (depth > 6) { warn(where, "تداخل ملفات include عميق جداً"); return obj }
        val loaded = try { readJson(inc) as? JsonObject } catch (e: QBookException) { errors += Issue(where, e.message ?: ""); null }
            ?: return obj
        val base = resolve(loaded, inc, depth + 1)
        return JsonObject(base + obj.filterKeys { it != "include" } + ("__file" to JsonPrimitive(inc)))
    }

    /** A field that is an inline array or a path to a JSON file holding it. */
    private fun listField(obj: JsonObject, key: String, where: String): List<JsonElement> {
        return when (val v = obj[key]) {
            null, JsonNull -> emptyList()
            is JsonArray -> v
            is JsonPrimitive -> {
                val loaded = try { readJson(v.content) } catch (e: QBookException) { warn(where, e.message ?: ""); return emptyList() }
                when (loaded) {
                    is JsonArray -> loaded
                    is JsonObject -> loaded.arr(key) ?: emptyList()
                    else -> emptyList()
                }
            }
            else -> { warn(where, "الحقل $key يجب أن يكون مصفوفة أو مسار ملف"); emptyList() }
        }
    }

    // ------------------------------------------------------------------ book
    private fun parseBook(o: JsonObject): Book {
        if (o.str("format") != "qbook") throw QBookException("هذا الملف ليس حزمة كتاب QBook (الحقل format يجب أن يكون \"qbook\").")
        val fv = o.str("formatVersion") ?: "1.0"
        val major = fv.substringBefore('.').toIntOrNull()
        if (major != QBOOK_MAJOR) throw QBookException("إصدار التنسيق $fv غير مدعوم في هذا الإصدار من التطبيق. حدّث التطبيق.")
        val id = o.str("id")?.trim().orEmpty()
        if (!Regex("^[a-z0-9._-]{3,100}$").matches(id)) throw QBookException("معرّف الكتاب (id) مفقود أو غير صالح.")
        val title = o.str("title")?.trim().takeUnless { it.isNullOrEmpty() } ?: throw QBookException("عنوان الكتاب (title) مفقود.")
        val language = o.str("language") ?: "ar"
        val rtl = when (o.str("direction")) { "ltr" -> false; "rtl" -> true; else -> language.substringBefore('-') in setOf("ar", "fa", "ur", "he") }
        val original = o.obj("original")?.let { parseOriginal(it) }
        val unitsJson = o.arr("units") ?: throw QBookException("الكتاب لا يحتوي على وحدات (units).")
        val units = unitsJson.mapIndexedNotNull { i, el ->
            val uo = el as? JsonObject ?: run { warn("units[$i]", "الوحدة ليست كائناً"); return@mapIndexedNotNull null }
            parseUnit(resolve(uo, "units[$i]"), i)
        }.let { parsed ->
            // Units without a printed number are numbered in order; front/back matter is not counted.
            var n = 0
            parsed.map { u ->
                when {
                    u.isMatter -> u.copy(number = null)
                    u.number != null -> u.also { n = it.number!! }
                    else -> u.copy(number = ++n)
                }
            }
        }
        if (units.isEmpty()) throw QBookException("لم يُعثر على أي وحدة صالحة في الكتاب.")
        val bookQuestions = listField(o, "questions", "book.json").mapIndexedNotNull { i, q -> parseQuestion(q, "book.json/questions[$i]", null, null) }
        val glossary = listField(o, "glossary", "book.json").mapNotNull { g ->
            val go = g as? JsonObject ?: return@mapNotNull null
            val term = go.str("term") ?: return@mapNotNull null
            GlossaryEntry(term, go.str("en"), go.str("definition"), go.str("lesson"), go.int("page"))
        }
        val tests = listField(o, "tests", "book.json").mapNotNull { t -> parseTest(t) }
        val g = o.obj("grade")
        val pkg = o.obj("package")
        val compl = pkg?.obj("completeness")
        return Book(
            id = id, version = o.str("version") ?: "1.0.0", formatVersion = fv, language = language, rtl = rtl,
            title = title, subtitle = o.str("subtitle"), subject = o.str("subject"),
            grade = g?.let { Grade(it.int("level"), it.str("name"), it.str("stage")) },
            country = o.str("country"), edition = o.str("edition"), authors = o.strings("authors"),
            publisher = o.str("publisher"), description = o.str("description"),
            source = o.obj("source")?.let { BookSource(it.str("name"), it.str("evidence"), it.str("pdf"), it.str("pdfUrl"), it.str("pdfEvidence")) },
            cover = o.str("cover")?.takeIf { checkAsset(it, "cover") }, accentColor = color(o.str("accentColor")),
            original = original, units = units, glossary = glossary, bookQuestions = bookQuestions, tests = tests,
            packageInfo = pkg?.let {
                PackageInfo(it.str("createdBy"), it.str("createdAt"), it.str("tool"), it.str("license"), it.str("rights"),
                    it.str("sourceUrl"), compl?.str("status"), compl?.strings("notes").orEmpty())
            },
        )
    }

    private fun checkAsset(path: String, where: String): Boolean {
        if (!safePath(path)) { warn(where, "مسار غير آمن: $path"); return false }
        if (!src.exists(path)) { warn(where, "ملف غير موجود: $path"); return false }
        return true
    }

    private fun parseOriginal(o: JsonObject): OriginalBook? {
        val labels: PageLabels = when (val l = o["pageLabels"]) {
            is JsonArray -> PageLabels.Explicit(l.map { (it as? JsonPrimitive)?.content.orEmpty() })
            is JsonObject -> PageLabels.Offset(l.int("firstNumberedPage") ?: 1, l.int("firstNumber") ?: 1)
            else -> PageLabels.None
        }
        return when (o.str("type")) {
            "pdf" -> {
                val f = o.str("file")
                if (f == null || !checkAsset(f, "original")) { warn("original", "ملف الكتاب الأصلي غير موجود"); null }
                else {
                    val imgs = o.obj("pageImages")?.entries?.mapNotNull { (k, v) ->
                        val page = k.toIntOrNull()?.takeIf { it >= 1 }
                        val path = (v as? JsonPrimitive)?.content
                        if (page == null || path == null) { warn("original.pageImages", "مدخل غير صالح: $k"); null }
                        else if (!checkAsset(path, "original.pageImages")) null else page to path
                    }?.toMap().orEmpty()
                    OriginalBook(OriginalBook.Type.PDF, f, emptyList(), o.int("pageCount"), labels, imgs)
                }
            }
            "images" -> {
                val pages = o.strings("pages").filter { checkAsset(it, "original.pages") }
                if (pages.isEmpty()) null else OriginalBook(OriginalBook.Type.IMAGES, null, pages, pages.size, labels)
            }
            else -> { warn("original", "نوع الكتاب الأصلي غير معروف: ${o.str("type")}"); null }
        }
    }

    private fun parseUnit(o: JsonObject, index: Int): BookUnit? {
        val where = o.str("__file") ?: "units[$index]"
        val id = o.str("id") ?: run { errors += Issue(where, "الوحدة بلا معرّف id"); return null }
        val lessons = o.arr("lessons").orEmpty().mapIndexedNotNull { i, el ->
            val lo = el as? JsonObject ?: return@mapIndexedNotNull null
            parseLesson(resolve(lo, "$where/lessons[$i]"), id, "$where/lessons[$i]")
        }
        val lessonIds = lessons.map { it.id }.toSet()
        val unitQuestions = listField(o, "questions", where).mapIndexedNotNull { i, q ->
            val ref = (q as? JsonObject)?.str("lesson")
            val lid = if (ref != null && ref in lessonIds) ref else {
                if (ref != null) warn("$where/questions[$i]", "الدرس $ref غير موجود في هذه الوحدة")
                null
            }
            parseQuestion(q, "$where/questions[$i]", id, lid)
        }
        return BookUnit(
            id = id, number = o.int("number"), title = o.str("title") ?: id, titleEn = o.str("titleEn"),
            color = color(o.str("color")), pages = o.range("pages"), intro = o.str("intro"), objectives = o.strings("objectives"),
            image = o.str("image")?.takeIf { checkAsset(it, "$where/image") }, lessons = lessons, questions = unitQuestions,
            blocks = parseBlocks(o.arr("blocks"), where, id),
            kind = when (val k = o.str("kind")) { null, "unit" -> "unit"; "front", "back" -> k; else -> { warn(where, "نوع وحدة غير معروف: $k"); "unit" } },
        )
    }

    private fun parseLesson(o: JsonObject, unitId: String, fallbackWhere: String): Lesson? {
        val where = o.str("__file") ?: fallbackWhere
        val id = o.str("id") ?: run { errors += Issue(where, "درس بلا معرّف id"); return null }
        if (o["blocks"] !is JsonArray) warn(where, "الدرس $id لا يحتوي على كتل محتوى (blocks)")
        val questions = listField(o, "questions", where).mapIndexedNotNull { i, q -> parseQuestion(q, "$where/questions[$i]", unitId, id) }
        return Lesson(
            id = id, unitId = unitId, title = o.str("title") ?: id, titleEn = o.str("titleEn"), kind = o.str("kind") ?: "lesson",
            summary = o.str("summary"), pages = o.range("pages"), objectives = o.strings("objectives"), keyTerms = o.strings("keyTerms"),
            blocks = parseBlocks(o.arr("blocks"), where, unitId, id), questions = questions,
        )
    }

    // ------------------------------------------------------------------ blocks
    private fun parseBlocks(a: JsonArray?, where: String, unitId: String?, lessonId: String? = null): List<Block> =
        a.orEmpty().mapIndexedNotNull { i, el ->
            try { parseBlock(el as? JsonObject ?: return@mapIndexedNotNull null, "$where/blocks[$i]", unitId, lessonId) }
            catch (e: Exception) { warn("$where/blocks[$i]", "تعذّر قراءة الكتلة: ${e.message}"); null }
        }

    private fun parseBlock(o: JsonObject, where: String, unitId: String?, lessonId: String?): Block? {
        val meta = BlockMeta(o.str("id"), o.int("page"), o.str("origin") == "added", o.str("fallback"))
        fun need(key: String): String = o.str(key) ?: throw IllegalArgumentException("الحقل $key مفقود")
        return when (val type = o.str("type")) {
            "heading" -> Block.Heading(meta, need("text"), (o.int("level") ?: 2).coerceIn(2, 3))
            "paragraph" -> Block.Paragraph(meta, need("text"))
            "list" -> Block.ListBlock(meta, o.strings("items"), o.str("style") ?: "bullet")
            "image" -> parseImage(o, meta, where)
            "gallery" -> Block.Gallery(meta, o.arr("images").orEmpty().mapNotNull { (it as? JsonObject)?.let { io -> parseImage(io, meta, where) } })
            "equation" -> Block.Equation(meta, need("tex"), o.str("label"), o.str("caption"), o.str("dir") ?: "auto")
            "callout" -> Block.Callout(meta, o.str("variant") ?: "note", o.str("title"), o.str("text"), parseBlocks(o.arr("blocks"), where, unitId, lessonId))
            "definition" -> Block.Definition(meta, need("term"), o.str("termEn"), need("text"))
            "example" -> Block.Example(meta, o.str("title"), need("problem"), o.strings("given"),
                parseBlocks(o.arr("solution"), "$where/solution", unitId, lessonId), o.str("answer"))
            "activity" -> Block.Activity(meta, o.str("title"), o.str("goal"), o.strings("materials"), o.strings("steps"), o.str("observation"), o.str("conclusion"))
            "table" -> Block.Table(meta, o.strings("header"), o.arr("rows").orEmpty().map { r -> (r as? JsonArray).orEmpty().map { (it as? JsonPrimitive)?.content.orEmpty() } }, o.str("caption"))
            "scene3d" -> {
                val sc = o["scene"]
                when {
                    sc is JsonPrimitive && sc.isString -> {
                        if (!checkAsset(sc.content, where)) null
                        else Block.Scene3D(meta, sc.content, null, o.str("title"), o.str("caption"), o.str("poster")?.takeIf { checkAsset(it, where) })
                    }
                    sc is JsonObject -> Block.Scene3D(meta, null, sc.toString(), o.str("title") ?: sc.str("title"), o.str("caption"), o.str("poster")?.takeIf { checkAsset(it, where) })
                    else -> throw IllegalArgumentException("الحقل scene مفقود")
                }
            }
            "model3d" -> {
                val s = need("src")
                if (!checkAsset(s, where)) null else Block.Model3D(meta, s, o.str("title"), o.str("caption"), o.bool("autoRotate") ?: true)
            }
            "check" -> Block.Check(meta, o.obj("question")?.let { parseQuestion(it, "$where/question", unitId, lessonId, inline = true) }, o.str("questionId"))
            "divider" -> Block.Divider(meta)
            null -> throw IllegalArgumentException("الكتلة بلا نوع type")
            else -> { warn(where, "نوع كتلة غير مدعوم \"$type\" (سيتم تخطيه)"); Block.Unknown(meta, type) }
        }
    }

    private fun parseImage(o: JsonObject, meta: BlockMeta, where: String): Block.Image? {
        val s = o.str("src") ?: return null
        if (!checkAsset(s, where)) return null
        return Block.Image(meta, s, o.str("caption"), o.str("alt"), o.str("credit"), (o.dbl("width") ?: 1.0).toFloat().coerceIn(0.2f, 1f))
    }

    // ------------------------------------------------------------------ questions
    private fun parseQuestion(el: JsonElement, where: String, unitId: String?, lessonId: String?, inline: Boolean = false): Question? {
        val o = el as? JsonObject ?: run { warn(where, "السؤال ليس كائناً"); return null }
        val id = o.str("id") ?: if (inline) "inline-${where.hashCode()}" else run { warn(where, "سؤال بلا معرّف"); return null }
        if (!inline && !questionIds.add(id)) { warn(where, "معرّف سؤال مكرر: $id (تم تخطيه)"); return null }
        val type = QuestionType.of(o.str("type")) ?: run { warn(where, "نوع سؤال غير مدعوم: ${o.str("type")}"); return null }
        val stem = o.str("stem") ?: run { warn(where, "سؤال $id بلا نص"); return null }
        val choices = o.strings("choices")
        val ans = o["answer"]
        var answerIndex: Int? = null
        var answerIndexes = emptySet<Int>()
        var answerBool: Boolean? = null
        when (type) {
            QuestionType.MCQ -> {
                answerIndex = (ans as? JsonPrimitive)?.intOrNull
                if (choices.size < 2 || answerIndex == null || answerIndex !in choices.indices) { warn(where, "سؤال اختيار من متعدد غير صالح: $id"); return null }
            }
            QuestionType.MULTI -> {
                answerIndexes = (ans as? JsonArray).orEmpty().mapNotNull { (it as? JsonPrimitive)?.intOrNull }.filter { it in choices.indices }.toSet()
                if (choices.size < 2 || answerIndexes.isEmpty()) { warn(where, "سؤال متعدد الإجابات غير صالح: $id"); return null }
            }
            QuestionType.TRUE_FALSE -> {
                answerBool = (ans as? JsonPrimitive)?.let { it.booleanOrNull ?: when (it.content.lowercase()) { "true", "صح", "صواب" -> true; "false", "خطأ" -> false; else -> null } }
                    ?: run { warn(where, "سؤال صح/خطأ بلا إجابة: $id"); return null }
            }
            else -> Unit
        }
        val accept: List<List<String>> = o.arr("accept").orEmpty().map { a ->
            when (a) { is JsonArray -> a.mapNotNull { (it as? JsonPrimitive)?.content }; is JsonPrimitive -> listOf(a.content); else -> emptyList() }
        }
        if (type == QuestionType.FILL) {
            val blanks = Question.BLANK_REGEX.findAll(stem).count()
            if (blanks == 0 || accept.size < blanks || accept.take(blanks).any { it.isEmpty() }) { warn(where, "سؤال إكمال غير صالح: $id"); return null }
        }
        val value = o.dbl("value")
        if (type == QuestionType.NUMERIC && value == null) { warn(where, "سؤال عددي بلا قيمة value: $id"); return null }
        val items = o.strings("items")
        if (type == QuestionType.ORDER && items.size < 2) { warn(where, "سؤال ترتيب غير صالح: $id"); return null }
        val pairs = o.arr("pairs").orEmpty().mapNotNull { p -> (p as? JsonObject)?.let { po -> val l = po.str("left"); val r = po.str("right"); if (l != null && r != null) l to r else null } }
        if (type == QuestionType.MATCH && pairs.size < 2) { warn(where, "سؤال توصيل غير صالح: $id"); return null }
        val (modelText, modelBlocks) = textOrBlocks(o["modelAnswer"], where, unitId, lessonId)
        if (type == QuestionType.OPEN && modelText == null && modelBlocks.isEmpty()) { warn(where, "سؤال مقالي بلا إجابة نموذجية: $id"); return null }
        val (explText, explBlocks) = textOrBlocks(o["explanation"], where, unitId, lessonId)
        val srcObj = o.obj("source")
        return Question(
            id = id, type = type, stem = stem, image = o.str("image")?.takeIf { checkAsset(it, where) }, scene = o.str("scene")?.takeIf { checkAsset(it, where) },
            choices = choices, shuffle = o.bool("shuffle") ?: true, answerIndex = answerIndex, answerIndexes = answerIndexes,
            answerBool = answerBool, correction = o.str("correction"), accept = accept, value = value,
            // A relative tolerance applies by default (2%), but not when the author gave only an absolute one.
            tolerance = o.dbl("tolerance") ?: if (o.dbl("absTolerance") != null) 0.0 else 0.02, absTolerance = o.dbl("absTolerance"), unit = o.str("unit"),
            items = items, pairs = pairs, modelAnswer = modelText, modelAnswerBlocks = modelBlocks, keywords = o.strings("keywords"),
            explanation = explText, explanationBlocks = explBlocks, hint = o.str("hint"), difficulty = (o.int("difficulty") ?: 2).coerceIn(1, 3),
            points = o.dbl("points") ?: 1.0, page = o.int("page") ?: srcObj?.int("page"), source = SourceKind.of(srcObj?.str("kind")),
            sourceRef = srcObj?.str("ref"), tags = o.strings("tags"), unitId = unitId, lessonId = lessonId,
        )
    }

    private fun textOrBlocks(el: JsonElement?, where: String, unitId: String?, lessonId: String?): Pair<String?, List<Block>> = when (el) {
        is JsonPrimitive -> el.content to emptyList()
        is JsonArray -> null to parseBlocks(el, where, unitId, lessonId)
        else -> null to emptyList()
    }

    private fun parseTest(el: JsonElement): TestDef? {
        val o = el as? JsonObject ?: return null
        val id = o.str("id") ?: return null
        val pick = o.obj("pick")?.let { p ->
            PickRule(p.strings("units"), p.strings("lessons"), p.int("count"), p.strings("types").mapNotNull { QuestionType.of(it) }.toSet())
        }
        return TestDef(id, o.str("title") ?: id, o.str("description"), o.strings("questionIds"), o.int("timeLimitMinutes"), o.bool("shuffle") ?: true, pick)
    }

    companion object {
        fun safePath(p: String): Boolean =
            p.isNotEmpty() && !p.startsWith("/") && !p.contains('\\') && p.split('/').none { it == ".." } && !p.contains(':')
    }
}
