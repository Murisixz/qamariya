// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

/** Supported major version of the QBook format. */
const val QBOOK_MAJOR = 1

data class Book(
    val id: String,
    val version: String,
    val formatVersion: String,
    val language: String,
    val rtl: Boolean,
    val title: String,
    val subtitle: String?,
    val subject: String?,
    val grade: Grade?,
    val country: String?,
    val edition: String?,
    val authors: List<String>,
    val publisher: String?,
    /** Where the book and its original PDF come from (SPEC §2, `source`); null when the package says nothing. */
    val source: BookSource?,
    val description: String?,
    val cover: String?,
    val accentColor: Long?,
    val original: OriginalBook?,
    val units: List<BookUnit>,
    val glossary: List<GlossaryEntry>,
    val bookQuestions: List<Question>,
    val tests: List<TestDef>,
    val packageInfo: PackageInfo?,
) {
    val lessons: List<Lesson> get() = units.flatMap { it.lessons }
    fun unit(id: String): BookUnit? = units.firstOrNull { it.id == id }
    fun lesson(id: String): Lesson? = units.firstNotNullOfOrNull { u -> u.lessons.firstOrNull { it.id == id } }
    fun unitOfLesson(lessonId: String): BookUnit? = units.firstOrNull { u -> u.lessons.any { it.id == lessonId } }

    /** Every question in the book, with its context resolved. */
    val allQuestions: List<Question> by lazy {
        units.flatMap { u -> u.lessons.flatMap { it.questions } + u.questions } + bookQuestions
    }
    fun question(id: String): Question? = allQuestions.firstOrNull { it.id == id }

    /** A lesson's own questions plus unit-review questions tagged with that lesson. */
    private val byLesson: Map<String, List<Question>> by lazy {
        buildMap {
            for (u in units) for (l in u.lessons) put(l.id, l.questions + u.questions.filter { it.lessonId == l.id })
        }
    }
    fun lessonQuestions(lessonId: String): List<Question> = byLesson[lessonId].orEmpty()

    /** Lesson after / before the given one, across unit boundaries. */
    fun nextLesson(id: String): Lesson? { val l = lessons; val i = l.indexOfFirst { it.id == id }; return l.getOrNull(i + 1) }
    fun previousLesson(id: String): Lesson? { val l = lessons; val i = l.indexOfFirst { it.id == id }; return if (i > 0) l[i - 1] else null }
}

data class Grade(val level: Int?, val name: String?, val stage: String?)

data class PackageInfo(
    val createdBy: String?,
    val createdAt: String?,
    val tool: String?,
    val license: String?,
    val rights: String?,
    val sourceUrl: String?,
    val completenessStatus: String?,
    val completenessNotes: List<String>,
)

data class OriginalBook(
    val type: Type,
    val file: String?,
    val pages: List<String>,
    val pageCount: Int?,
    val labels: PageLabels,
    /** Pre-rendered images of PDF pages whose look depends on annotations (e.g. covers stored as stamps),
     *  which the platform PDF renderer does not draw. Page index (1-based) → package path. */
    val pageImages: Map<Int, String> = emptyMap(),
) {
    enum class Type { PDF, IMAGES }
}

/** Printed page labels for original page indexes (1-based). */
sealed interface PageLabels {
    fun label(page: Int): String

    data object None : PageLabels { override fun label(page: Int) = "" }
    data class Explicit(val labels: List<String>) : PageLabels {
        override fun label(page: Int) = labels.getOrNull(page - 1).orEmpty()
    }
    data class Offset(val firstNumberedPage: Int, val firstNumber: Int) : PageLabels {
        override fun label(page: Int) = if (page >= firstNumberedPage) (page - firstNumberedPage + firstNumber).toString() else ""
    }
}

data class BookUnit(
    val id: String,
    /** Printed unit number; null for unnumbered front/back matter (`kind`). */
    val number: Int?,
    val title: String,
    val titleEn: String?,
    val color: Long?,
    val pages: IntRange?,
    val intro: String?,
    val objectives: List<String>,
    val image: String?,
    val lessons: List<Lesson>,
    val questions: List<Question>,
    val blocks: List<Block>,
    /** "unit" (default), "front" (preface, introduction) or "back" (appendix): front/back units have no number. */
    val kind: String = "unit",
) {
    val questionCount: Int get() = lessons.sumOf { it.questions.size } + questions.size
    val isMatter: Boolean get() = kind == "front" || kind == "back"
}

data class Lesson(
    val id: String,
    val unitId: String,
    val title: String,
    val titleEn: String?,
    val kind: String,
    val summary: String?,
    val pages: IntRange?,
    val objectives: List<String>,
    val keyTerms: List<String>,
    val blocks: List<Block>,
    val questions: List<Question>,
) {
    /** All scene blocks, including those nested in callouts and examples. */
    val scenes: List<Block.Scene3D> by lazy { blocks.flatten().filterIsInstance<Block.Scene3D>() }
}

fun List<Block>.flatten(): List<Block> = flatMap { b ->
    when (b) {
        is Block.Callout -> listOf(b) + b.blocks.flatten()
        is Block.Example -> listOf(b) + b.solution.flatten()
        else -> listOf(b)
    }
}

/** Fields shared by every block. */
data class BlockMeta(val id: String?, val page: Int?, val added: Boolean, val fallback: String?)

sealed interface Block {
    val meta: BlockMeta

    data class Heading(override val meta: BlockMeta, val text: String, val level: Int) : Block
    data class Paragraph(override val meta: BlockMeta, val text: String) : Block
    data class ListBlock(override val meta: BlockMeta, val items: List<String>, val style: String) : Block
    data class Image(override val meta: BlockMeta, val src: String, val caption: String?, val alt: String?, val credit: String?, val width: Float) : Block
    data class Gallery(override val meta: BlockMeta, val images: List<Image>) : Block
    data class Equation(override val meta: BlockMeta, val tex: String, val label: String?, val caption: String?, val dir: String) : Block
    data class Callout(override val meta: BlockMeta, val variant: String, val title: String?, val text: String?, val blocks: List<Block>) : Block
    data class Definition(override val meta: BlockMeta, val term: String, val termEn: String?, val text: String) : Block
    data class Example(
        override val meta: BlockMeta, val title: String?, val problem: String, val given: List<String>,
        val solution: List<Block>, val answer: String?,
    ) : Block
    data class Activity(
        override val meta: BlockMeta, val title: String?, val goal: String?, val materials: List<String>,
        val steps: List<String>, val observation: String?, val conclusion: String?,
    ) : Block
    data class Table(override val meta: BlockMeta, val header: List<String>, val rows: List<List<String>>, val caption: String?) : Block
    /** A 3D scene: [scenePath] points into the package, or [inlineJson] holds the scene itself. */
    data class Scene3D(
        override val meta: BlockMeta, val scenePath: String?, val inlineJson: String?, val title: String?,
        val caption: String?, val poster: String?,
    ) : Block
    data class Model3D(override val meta: BlockMeta, val src: String, val title: String?, val caption: String?, val autoRotate: Boolean) : Block
    data class Check(override val meta: BlockMeta, val question: Question?, val questionId: String?) : Block
    data class Divider(override val meta: BlockMeta) : Block
    /** A block type this app version does not understand (forward compatibility). */
    data class Unknown(override val meta: BlockMeta, val type: String) : Block
}

enum class QuestionType(val key: String) {
    MCQ("mcq"), MULTI("multi"), TRUE_FALSE("truefalse"), FILL("fill"), NUMERIC("numeric"), ORDER("order"), MATCH("match"), OPEN("open");

    val autoGraded: Boolean get() = this != OPEN

    companion object {
        fun of(key: String?): QuestionType? = entries.firstOrNull { it.key == key?.lowercase() }
    }
}

enum class SourceKind(val key: String) {
    BOOK("book"), AUTHOR("author"), GENERATED("generated");

    companion object {
        fun of(key: String?): SourceKind = entries.firstOrNull { it.key == key?.lowercase() } ?: AUTHOR
    }
}

data class Question(
    val id: String,
    val type: QuestionType,
    val stem: String,
    val image: String?,
    val scene: String?,
    val choices: List<String>,
    val shuffle: Boolean,
    val answerIndex: Int?,
    val answerIndexes: Set<Int>,
    val answerBool: Boolean?,
    val correction: String?,
    val accept: List<List<String>>,
    val value: Double?,
    val tolerance: Double,
    val absTolerance: Double?,
    val unit: String?,
    val items: List<String>,
    val pairs: List<Pair<String, String>>,
    val modelAnswer: String?,
    val modelAnswerBlocks: List<Block>,
    val keywords: List<String>,
    val explanation: String?,
    val explanationBlocks: List<Block>,
    val hint: String?,
    val difficulty: Int,
    val points: Double,
    val page: Int?,
    val source: SourceKind,
    val sourceRef: String?,
    val tags: List<String>,
    /** Resolved context: the unit (null for book-level questions) and lesson it belongs to. */
    val unitId: String?,
    val lessonId: String?,
) {
    /** Number of blanks in a fill-in question. */
    val blankCount: Int get() = BLANK_REGEX.findAll(stem).count()

    companion object {
        val BLANK_REGEX = Regex("_{4,}")
    }
}

data class TestDef(
    val id: String,
    val title: String,
    val description: String?,
    val questionIds: List<String>,
    val timeLimitMinutes: Int?,
    val shuffle: Boolean,
    val pick: PickRule?,
)

data class PickRule(val units: List<String>, val lessons: List<String>, val count: Int?, val types: Set<QuestionType>)

data class GlossaryEntry(val term: String, val en: String?, val definition: String?, val lesson: String?, val page: Int?)

/** A problem found while reading a package. */
data class Issue(val where: String, val message: String)

/**
 * Provenance shown at the end of every book. Each part is optional: a missing [name] or [pdf]
 * is shown as «المصدر غير معروف», never guessed.
 */
data class BookSource(
    val name: String?,
    val evidence: String?,
    val pdf: String?,
    val pdfUrl: String?,
    val pdfEvidence: String?,
)
