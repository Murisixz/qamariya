// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

import kotlin.random.Random

/** What the student chose to be tested on. */
data class Selection(val wholeBook: Boolean = false, val unitIds: Set<String> = emptySet(), val lessonIds: Set<String> = emptySet()) {
    val isEmpty: Boolean get() = !wholeBook && unitIds.isEmpty() && lessonIds.isEmpty()
}

data class QuizOptions(
    val count: Int? = 10,
    val types: Set<QuestionType> = QuestionType.entries.toSet(),
    val sources: Set<SourceKind> = SourceKind.entries.toSet(),
    val shuffleQuestions: Boolean = true,
    val seed: Long = System.currentTimeMillis(),
)

/** A question prepared for presentation: shuffled orders are fixed when the quiz is built. */
data class QuizItem(
    val question: Question,
    /** Display order of choices (indexes into question.choices). */
    val choiceOrder: List<Int>,
    /** Initial (shuffled) arrangement for order questions. */
    val orderStart: List<Int>,
    /** Display order of the right-hand column for match questions. */
    val matchRightOrder: List<Int>,
)

object QuizBuilder {
    /** Questions belonging to a selection, following SPEC §7.1. */
    fun questionsFor(book: Book, sel: Selection): List<Question> {
        if (sel.wholeBook) return book.allQuestions
        val out = LinkedHashMap<String, Question>()
        for (u in book.units) {
            if (u.id in sel.unitIds) {
                u.lessons.forEach { l -> l.questions.forEach { out[it.id] = it } }
                u.questions.forEach { out[it.id] = it }
                continue
            }
            for (l in u.lessons) if (l.id in sel.lessonIds) l.questions.forEach { out[it.id] = it }
            for (q in u.questions) if (q.lessonId != null && q.lessonId in sel.lessonIds) out[q.id] = q
        }
        return out.values.toList()
    }

    fun build(book: Book, sel: Selection, opt: QuizOptions): List<QuizItem> {
        val rnd = Random(opt.seed)
        val pool = questionsFor(book, sel).filter { it.type in opt.types && it.source in opt.sources }
        val picked = pick(pool, opt.count, opt.shuffleQuestions, rnd)
        return picked.map { prepare(it, rnd) }
    }

    fun buildTest(book: Book, test: TestDef, seed: Long): List<QuizItem> {
        val rnd = Random(seed)
        val qs: List<Question> = if (test.questionIds.isNotEmpty()) {
            test.questionIds.mapNotNull { book.question(it) }.let { if (test.shuffle) it.shuffled(rnd) else it }
        } else {
            val p = test.pick ?: return emptyList()
            val sel = Selection(wholeBook = p.units.isEmpty() && p.lessons.isEmpty(), unitIds = p.units.toSet(), lessonIds = p.lessons.toSet())
            val pool = questionsFor(book, sel).filter { p.types.isEmpty() || it.type in p.types }
            pick(pool, p.count, true, rnd)
        }
        return qs.map { prepare(it, rnd) }
    }

    /** Picks [count] questions, spreading them across lessons (round-robin) so every part is covered. */
    private fun pick(pool: List<Question>, count: Int?, shuffle: Boolean, rnd: Random): List<Question> {
        if (count == null || count >= pool.size) return if (shuffle) pool.shuffled(rnd) else pool
        val groups = pool.groupBy { it.lessonId ?: it.unitId ?: "" }.values.map { (if (shuffle) it.shuffled(rnd) else it).toMutableList() }
            .let { if (shuffle) it.shuffled(rnd) else it }
        val out = ArrayList<Question>()
        var k = 0
        while (out.size < count) {
            val g = groups[k % groups.size]
            if (g.isNotEmpty()) out += g.removeAt(0)
            k++
            if (groups.all { it.isEmpty() }) break
        }
        return if (shuffle) out.shuffled(rnd) else out
    }

    fun prepare(q: Question, rnd: Random): QuizItem {
        val choiceOrder = if (q.shuffle && (q.type == QuestionType.MCQ || q.type == QuestionType.MULTI)) q.choices.indices.shuffled(rnd) else q.choices.indices.toList()
        var orderStart = q.items.indices.toList()
        if (q.type == QuestionType.ORDER) {
            repeat(5) { if (orderStart == q.items.indices.toList()) orderStart = q.items.indices.shuffled(rnd) }
        }
        val rightOrder = if (q.type == QuestionType.MATCH) q.pairs.indices.shuffled(rnd) else emptyList()
        return QuizItem(q, choiceOrder, orderStart, rightOrder)
    }
}
