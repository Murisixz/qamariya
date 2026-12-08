// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

/**
 * Links original textbook pages with the content that explains them (SPEC §3.1):
 * for every page, the lessons that cover it, the 3D scenes and figures taken from it and
 * the questions that refer to it.
 */
class PageIndex(val book: Book) {
    data class SceneRef(val lesson: Lesson, val block: Block.Scene3D, val blockIndex: Int)
    data class BlockRef(val lesson: Lesson, val blockIndex: Int)

    private val lessonsByPage = HashMap<Int, MutableList<Lesson>>()
    private val scenesByPage = HashMap<Int, MutableList<SceneRef>>()
    private val firstBlockByPage = HashMap<Int, MutableList<BlockRef>>()
    private val questionsByPage = HashMap<Int, MutableList<Question>>()

    init {
        for (l in book.lessons) {
            l.pages?.forEach { p -> lessonsByPage.getOrPut(p) { mutableListOf() } += l }
            val seenPages = HashSet<Int>()
            l.blocks.forEachIndexed { i, b ->
                val p = b.meta.page
                if (p != null && seenPages.add(p)) firstBlockByPage.getOrPut(p) { mutableListOf() } += BlockRef(l, i)
                val nested = listOf(b) + when (b) { is Block.Callout -> b.blocks.flatten(); is Block.Example -> b.solution.flatten(); else -> emptyList() }
                nested.filterIsInstance<Block.Scene3D>().forEach { s ->
                    val sp = s.meta.page ?: p ?: l.pages?.first
                    if (sp != null) scenesByPage.getOrPut(sp) { mutableListOf() } += SceneRef(l, s, i)
                }
            }
            // a lesson whose blocks carry no page numbers still links to its first page
            if (l.pages != null && firstBlockByPage[l.pages.first]?.none { it.lesson.id == l.id } != false && seenPages.isEmpty()) {
                firstBlockByPage.getOrPut(l.pages.first) { mutableListOf() } += BlockRef(l, 0)
            }
        }
        for (q in book.allQuestions) q.page?.let { questionsByPage.getOrPut(it) { mutableListOf() } += q }
    }

    val pageCount: Int get() = book.original?.pageCount ?: (book.original?.pages?.size ?: 0)

    fun label(page: Int): String = book.original?.labels?.label(page).orEmpty()

    /** Lessons covering [page]; falls back to blocks tagged with the page. */
    fun lessonsFor(page: Int): List<Lesson> =
        (lessonsByPage[page].orEmpty() + firstBlockByPage[page].orEmpty().map { it.lesson }).distinctBy { it.id }

    fun scenesFor(page: Int): List<SceneRef> = scenesByPage[page].orEmpty()
    fun questionsFor(page: Int): List<Question> = questionsByPage[page].orEmpty()

    /** Where to open a lesson so that it shows the explanation of [page]. */
    fun blockFor(page: Int, lessonId: String): Int? = firstBlockByPage[page]?.firstOrNull { it.lesson.id == lessonId }?.blockIndex

    /** The unit whose page range contains [page]. */
    fun unitFor(page: Int): BookUnit? = book.units.firstOrNull { it.pages?.contains(page) == true }
        ?: lessonsFor(page).firstOrNull()?.let { book.unit(it.unitId) }

    fun hasAnything(page: Int) = lessonsFor(page).isNotEmpty() || scenesFor(page).isNotEmpty() || questionsFor(page).isNotEmpty()
}
