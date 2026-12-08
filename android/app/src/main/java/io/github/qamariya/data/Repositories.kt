// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import io.github.qamariya.data.db.AnswerEntity
import io.github.qamariya.data.db.AppDatabase
import io.github.qamariya.data.db.AttemptEntity
import io.github.qamariya.data.db.BookEntity
import io.github.qamariya.data.db.LessonProgressEntity
import io.github.qamariya.format.Book
import io.github.qamariya.format.Issue
import io.github.qamariya.format.PageIndex
import io.github.qamariya.format.QBookParser
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

/** A parsed, installed book. */
class LoadedBook(val book: Book, val dir: File, val warnings: List<Issue>) {
    val pages: PageIndex by lazy { PageIndex(book) }
    private val source = DirSource(dir)
    fun file(path: String?): File? = path?.let { source.file(it) }
}

class BookRepository(private val db: AppDatabase, private val files: BookFiles) {
    private val cache = LinkedHashMap<String, LoadedBook>()
    private val lock = Mutex()

    val books: Flow<List<BookEntity>> = db.books().observeAll()
    fun observe(id: String): Flow<BookEntity?> = db.books().observe(id)

    /** Moves a staged import into place (replacing an older copy) and records it. */
    suspend fun commit(staged: BookImporter.Staged): ImportResult = withContext(Dispatchers.IO) {
        lock.withLock {
            val previous = db.books().get(staged.bookId)
            val target = files.dir(staged.bookId)
            if (target.exists()) {
                val old = File(files.root, ".old-${System.nanoTime()}")
                target.renameTo(old)
                old.deleteRecursively()
            }
            if (!staged.dir.renameTo(target)) {
                staged.dir.copyRecursively(target, overwrite = true)
                staged.dir.deleteRecursively()
            }
            cache.remove(staged.bookId)
            val parsed = QBookParser(DirSource(target)).parse()
            val book = parsed.book ?: throw ImportException("تعذّر قراءة الكتاب بعد تثبيته.")
            val now = System.currentTimeMillis()
            db.books().upsert(
                BookEntity(
                    id = book.id, title = book.title, subtitle = book.subtitle, version = book.version, subject = book.subject,
                    gradeLevel = book.grade?.level, gradeName = book.grade?.name, accentColor = book.accentColor,
                    coverPath = book.cover, unitCount = book.units.size, lessonCount = book.lessons.size,
                    questionCount = book.allQuestions.size, sceneCount = book.lessons.sumOf { it.scenes.size },
                    pageCount = book.original?.pageCount ?: book.original?.pages?.size ?: 0, hasOriginal = book.original != null,
                    sizeBytes = staged.sizeBytes, importedAt = previous?.importedAt ?: now, lastOpenedAt = now,
                    lastLessonId = previous?.lastLessonId?.takeIf { book.lesson(it) != null }, lastPage = previous?.lastPage,
                    warningCount = parsed.warnings.size, completeness = book.packageInfo?.completenessStatus,
                ),
            )
            ImportResult(book.id, book.title, staged.warnings, previous?.version)
        }
    }

    suspend fun load(id: String): LoadedBook = withContext(Dispatchers.IO) {
        lock.withLock {
            cache[id]?.let { return@withContext it }
            val dir = files.dir(id)
            if (!File(dir, "book.json").exists()) throw ImportException("الكتاب غير موجود. ربما حُذف.")
            val r = QBookParser(DirSource(dir)).parse()
            val book = r.book ?: throw ImportException(r.errors.firstOrNull()?.message ?: "تعذّر قراءة الكتاب.")
            val lb = LoadedBook(book, dir, r.warnings)
            cache[id] = lb
            while (cache.size > 2) cache.remove(cache.keys.first())
            lb
        }
    }

    fun cached(id: String): LoadedBook? = cache[id]

    suspend fun delete(id: String) = withContext(Dispatchers.IO) {
        lock.withLock {
            cache.remove(id)
            files.dir(id).deleteRecursively()
            db.books().delete(id)
            db.progress().deleteBook(id)
            db.quiz().deleteAnswers(id)
            db.quiz().deleteAttempts(id)
        }
    }

    suspend fun touch(id: String) = db.books().touch(id, System.currentTimeMillis())
    suspend fun setLastLesson(id: String, lessonId: String) = db.books().setLastLesson(id, lessonId, System.currentTimeMillis())
    suspend fun setLastPage(id: String, page: Int) = db.books().setLastPage(id, page, System.currentTimeMillis())
}

class ProgressRepository(private val db: AppDatabase) {
    fun observe(bookId: String): Flow<Map<String, LessonProgressEntity>> =
        db.progress().observeBook(bookId).map { list -> list.associateBy { it.lessonId } }

    fun observeAll(): Flow<List<LessonProgressEntity>> = db.progress().observeAll()

    /** Records reading progress; progress only grows and completion is sticky. */
    suspend fun update(bookId: String, lessonId: String, fraction: Float, completed: Boolean) {
        val old = db.progress().get(bookId, lessonId)
        val p = maxOf(old?.progress ?: 0f, fraction.coerceIn(0f, 1f))
        val done = completed || old?.completed == true
        if (old != null && old.progress == p && old.completed == done) return
        db.progress().upsert(LessonProgressEntity(bookId, lessonId, if (done) 1f else p, done, System.currentTimeMillis()))
    }

    suspend fun setCompleted(bookId: String, lessonId: String, completed: Boolean) {
        val old = db.progress().get(bookId, lessonId)
        db.progress().upsert(LessonProgressEntity(bookId, lessonId, if (completed) 1f else (old?.progress ?: 0f).coerceAtMost(0.99f), completed, System.currentTimeMillis()))
    }
}

class QuizRepository(private val db: AppDatabase) {
    fun attempts(bookId: String) = db.quiz().observeAttempts(bookId)
    fun latestResults(bookId: String) = db.quiz().observeLatest(bookId)
    suspend fun attempt(id: Long) = db.quiz().attempt(id)
    suspend fun answers(id: Long) = db.quiz().answers(id)

    suspend fun save(attempt: AttemptEntity, answers: List<AnswerEntity>): Long {
        val id = db.quiz().insertAttempt(attempt)
        db.quiz().insertAnswers(answers.map { it.copy(attemptId = id) })
        return id
    }
}

private val Context.dataStore by preferencesDataStore(name = "settings")

enum class ThemeMode { SYSTEM, LIGHT, DARK }
enum class ReadingFont { NASKH, SANS }

data class Settings(
    val theme: ThemeMode = ThemeMode.SYSTEM,
    val readingFont: ReadingFont = ReadingFont.NASKH,
    val textScale: Float = 1f,
    val easternDigits: Boolean = true,
    val convertContentDigits: Boolean = false,
    val quizCount: Int = 10,
    val practiceMode: Boolean = true,
)

class SettingsRepository(private val context: Context) {
    private object K {
        val theme = stringPreferencesKey("theme")
        val font = stringPreferencesKey("readingFont")
        val scale = floatPreferencesKey("textScale")
        val eastern = booleanPreferencesKey("easternDigits")
        val convert = booleanPreferencesKey("convertContentDigits")
        val count = intPreferencesKey("quizCount")
        val practice = booleanPreferencesKey("practiceMode")
    }

    val settings: Flow<Settings> = context.dataStore.data.map { p ->
        Settings(
            theme = runCatching { ThemeMode.valueOf(p[K.theme] ?: "SYSTEM") }.getOrDefault(ThemeMode.SYSTEM),
            readingFont = runCatching { ReadingFont.valueOf(p[K.font] ?: "NASKH") }.getOrDefault(ReadingFont.NASKH),
            textScale = p[K.scale] ?: 1f,
            easternDigits = p[K.eastern] ?: true,
            convertContentDigits = p[K.convert] ?: false,
            quizCount = p[K.count] ?: 10,
            practiceMode = p[K.practice] ?: true,
        )
    }

    suspend fun update(f: (Settings) -> Settings) {
        context.dataStore.edit { p ->
            val cur = Settings(
                theme = runCatching { ThemeMode.valueOf(p[K.theme] ?: "SYSTEM") }.getOrDefault(ThemeMode.SYSTEM),
                readingFont = runCatching { ReadingFont.valueOf(p[K.font] ?: "NASKH") }.getOrDefault(ReadingFont.NASKH),
                textScale = p[K.scale] ?: 1f, easternDigits = p[K.eastern] ?: true, convertContentDigits = p[K.convert] ?: false,
                quizCount = p[K.count] ?: 10, practiceMode = p[K.practice] ?: true,
            )
            val n = f(cur)
            p[K.theme] = n.theme.name; p[K.font] = n.readingFont.name; p[K.scale] = n.textScale
            p[K.eastern] = n.easternDigits; p[K.convert] = n.convertContentDigits; p[K.count] = n.quizCount; p[K.practice] = n.practiceMode
        }
    }
}
