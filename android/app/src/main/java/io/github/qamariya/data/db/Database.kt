// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.data.db

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String?,
    val version: String,
    val subject: String?,
    val gradeLevel: Int?,
    val gradeName: String?,
    val accentColor: Long?,
    val coverPath: String?,
    val unitCount: Int,
    val lessonCount: Int,
    val questionCount: Int,
    val sceneCount: Int,
    val pageCount: Int,
    val hasOriginal: Boolean,
    val sizeBytes: Long,
    val importedAt: Long,
    val lastOpenedAt: Long,
    val lastLessonId: String?,
    val lastPage: Int?,
    val warningCount: Int,
    val completeness: String?,
)

@Entity(tableName = "lesson_progress", primaryKeys = ["bookId", "lessonId"])
data class LessonProgressEntity(
    val bookId: String,
    val lessonId: String,
    val progress: Float,
    val completed: Boolean,
    val updatedAt: Long,
)

@Entity(tableName = "attempts")
data class AttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val bookId: String,
    val title: String,
    val scopeLabel: String,
    val mode: String,
    val startedAt: Long,
    val finishedAt: Long,
    val total: Int,
    val correct: Int,
    val autoTotal: Int,
    val selfTotal: Int,
    val score: Double,
    /** Serialized quiz items (question ids + shuffled orders) so the attempt can be reviewed exactly. */
    val itemsJson: String,
)

@Entity(tableName = "answers", primaryKeys = ["attemptId", "questionId"])
data class AnswerEntity(
    val attemptId: Long,
    val bookId: String,
    val questionId: String,
    val position: Int,
    val correct: Boolean,
    val autoGraded: Boolean,
    val answered: Boolean,
    val responseJson: String?,
    val answeredAt: Long,
)

data class QuestionLast(val questionId: String, val correct: Boolean)

@Dao
interface BookDao {
    @Query("SELECT * FROM books ORDER BY lastOpenedAt DESC, importedAt DESC")
    fun observeAll(): Flow<List<BookEntity>>

    @Query("SELECT * FROM books WHERE id = :id")
    suspend fun get(id: String): BookEntity?

    @Query("SELECT * FROM books WHERE id = :id")
    fun observe(id: String): Flow<BookEntity?>

    @Upsert
    suspend fun upsert(book: BookEntity)

    @Query("DELETE FROM books WHERE id = :id")
    suspend fun delete(id: String)

    @Query("UPDATE books SET lastOpenedAt = :t WHERE id = :id")
    suspend fun touch(id: String, t: Long)

    @Query("UPDATE books SET lastLessonId = :lessonId, lastOpenedAt = :t WHERE id = :id")
    suspend fun setLastLesson(id: String, lessonId: String, t: Long)

    @Query("UPDATE books SET lastPage = :page, lastOpenedAt = :t WHERE id = :id")
    suspend fun setLastPage(id: String, page: Int, t: Long)
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM lesson_progress WHERE bookId = :bookId")
    fun observeBook(bookId: String): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    fun observeAll(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE bookId = :bookId AND lessonId = :lessonId")
    suspend fun get(bookId: String, lessonId: String): LessonProgressEntity?

    @Upsert
    suspend fun upsert(p: LessonProgressEntity)

    @Query("DELETE FROM lesson_progress WHERE bookId = :bookId")
    suspend fun deleteBook(bookId: String)
}

@Dao
interface QuizDao {
    @Insert
    suspend fun insertAttempt(a: AttemptEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnswers(list: List<AnswerEntity>)

    @Query("SELECT * FROM attempts WHERE bookId = :bookId ORDER BY finishedAt DESC")
    fun observeAttempts(bookId: String): Flow<List<AttemptEntity>>

    @Query("SELECT * FROM attempts WHERE id = :id")
    suspend fun attempt(id: Long): AttemptEntity?

    @Query("SELECT * FROM answers WHERE attemptId = :id ORDER BY position")
    suspend fun answers(id: Long): List<AnswerEntity>

    /** Latest result for every question the student has answered in a book. */
    @Query(
        """SELECT a.questionId AS questionId, a.correct AS correct FROM answers a
           WHERE a.bookId = :bookId AND a.answered = 1 AND a.answeredAt = (
             SELECT MAX(b.answeredAt) FROM answers b WHERE b.bookId = :bookId AND b.questionId = a.questionId AND b.answered = 1)""",
    )
    fun observeLatest(bookId: String): Flow<List<QuestionLast>>

    @Query("DELETE FROM attempts WHERE bookId = :bookId")
    suspend fun deleteAttempts(bookId: String)

    @Query("DELETE FROM answers WHERE bookId = :bookId")
    suspend fun deleteAnswers(bookId: String)
}

@Database(
    entities = [BookEntity::class, LessonProgressEntity::class, AttemptEntity::class, AnswerEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun books(): BookDao
    abstract fun progress(): ProgressDao
    abstract fun quiz(): QuizDao

    companion object {
        fun create(context: Context): AppDatabase =
            Room.databaseBuilder(context, AppDatabase::class.java, "qamariya.db").build()
    }
}
