// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class MapSource(private val files: Map<String, String>) : PackageSource {
    override fun readText(path: String) = files[path]
    override fun exists(path: String) = path in files || path.startsWith("images/") || path.startsWith("original/")
}

class FormatTest {
    private val book = """
    { "format":"qbook", "formatVersion":"1.0", "id":"test.book", "version":"1.0.0", "language":"ar", "title":"كتاب",
      "original": {"type":"pdf","file":"original/b.pdf","pageCount":20,"pageLabels":{"firstNumberedPage":3,"firstNumber":1},
        "pageImages":{"1":"images/original/p001.webp","x":"images/bad.webp","20":"../escape.webp"}},
      "units":[{"include":"u1.json"}], "tests":[{"id":"t1","title":"اختبار","questionIds":["q1","r1"]}] }
    """
    private val unit = """
    { "id":"u1", "title":"الوحدة الأولى", "pages":[3,10],
      "lessons":[{"id":"l1","title":"درس","include":"l1.json"}, {"id":"l2","title":"درس ٢","blocks":[]}],
      "questions":[{"id":"r1","type":"truefalse","stem":"س","answer":false,"lesson":"l2"},
                   {"id":"r2","type":"open","stem":"علل","modelAnswer":"لأن ..."}] }
    """
    private val lesson = """
    { "pages":[3,5], "blocks":[
        {"type":"heading","text":"عنوان","page":3},
        {"type":"paragraph","text":"نص **مهم** و ${'$'}ك ع${'$'}","page":3},
        {"type":"scene3d","scene":"scenes/a.json","page":4},
        {"type":"mystery","page":5}
      ],
      "questions":[
        {"id":"q1","type":"mcq","stem":"اختر","choices":["أ","ب","ج"],"answer":2,"page":4},
        {"id":"q2","type":"fill","stem":"الطاقة ____ تساوي ____","accept":[["الحركية","حركية"],["نصف ك ع^2"]]},
        {"id":"q6","type":"fill","stem":"س = ____ أو س = ____","accept":[["3.70"],["-0.70"]]},
        {"id":"q3","type":"numeric","stem":"احسب","value":3e8,"tolerance":0.01},
        {"id":"q4","type":"numeric","stem":"في أي عام؟","value":2018,"absTolerance":0.5},
        {"id":"q1","type":"mcq","stem":"مكرر","choices":["أ","ب"],"answer":0},
        {"id":"bad","type":"mcq","stem":"x","choices":["أ"],"answer":3}
      ] }
    """
    private val src = MapSource(mapOf("book.json" to book, "u1.json" to unit, "l1.json" to lesson, "scenes/a.json" to "{}"))

    @Test fun parsesIncludesAndSkipsBadItems() {
        val r = QBookParser(src).parse()
        val b = assertNotNull(r.book, r.errors.toString())
        assertTrue(r.errors.isEmpty(), r.errors.toString())
        assertEquals(1, b.units.size)
        val l1 = b.lesson("l1")!!
        assertEquals("l1", l1.id)
        assertEquals(3..5, l1.pages)
        assertEquals(4, l1.blocks.size)
        assertTrue(l1.blocks[3] is Block.Unknown)
        assertEquals(5, l1.questions.size) // duplicate and invalid skipped
        assertTrue(r.warnings.any { "مكرر" in it.message })
        assertEquals("l2", b.question("r1")!!.lessonId)
        assertEquals("u1", b.question("r2")!!.unitId)
        assertEquals("1", b.original!!.labels.label(3))
        assertEquals("", b.original!!.labels.label(2))
        // annotation-dependent pages carry pre-rendered images; bad keys and unsafe paths are dropped
        assertEquals(mapOf(1 to "images/original/p001.webp"), b.original!!.pageImages)
    }

    @Test fun rejectsWrongFormat() {
        val r = QBookParser(MapSource(mapOf("book.json" to """{"format":"other"}"""))).parse()
        assertNull(r.book)
        assertFalse(r.errors.isEmpty())
    }

    @Test fun quizSelection() {
        val b = QBookParser(src).parse().book!!
        assertEquals(setOf("q1", "q2", "q6", "q3", "q4"), QuizBuilder.questionsFor(b, Selection(lessonIds = setOf("l1"))).map { it.id }.toSet())
        assertEquals(setOf("r1"), QuizBuilder.questionsFor(b, Selection(lessonIds = setOf("l2"))).map { it.id }.toSet())
        assertEquals(7, QuizBuilder.questionsFor(b, Selection(unitIds = setOf("u1"))).size)
        assertEquals(7, QuizBuilder.questionsFor(b, Selection(wholeBook = true)).size)
        val quiz = QuizBuilder.build(b, Selection(wholeBook = true), QuizOptions(count = 3, seed = 7))
        assertEquals(3, quiz.size)
        assertEquals(2, QuizBuilder.buildTest(b, b.tests.first(), 1).size)
        // lesson counts include unit-review questions tagged with the lesson, like quiz selection does
        assertEquals(QuizBuilder.questionsFor(b, Selection(lessonIds = setOf("l2"))).map { it.id }.toSet(), b.lessonQuestions("l2").map { it.id }.toSet())
        assertEquals(QuizBuilder.questionsFor(b, Selection(lessonIds = setOf("l1"))).map { it.id }.toSet(), b.lessonQuestions("l1").map { it.id }.toSet())
    }

    @Test fun grading() {
        val b = QBookParser(src).parse().book!!
        assertTrue(Grader.grade(b.question("q1")!!, Response.Choice(2)).correct)
        assertFalse(Grader.grade(b.question("q1")!!, Response.Choice(0)).correct)
        assertTrue(Grader.grade(b.question("q2")!!, Response.Texts(listOf("حَرَكِيَّة", "نصف ك ع^2"))).correct)
        assertTrue(Grader.grade(b.question("q2")!!, Response.Texts(listOf("الحركيه", "نصف ك ع^2"))).correct)
        assertTrue(Grader.grade(b.question("q3")!!, Response.Number("٣ × ١٠^٨")).correct)
        assertTrue(Grader.grade(b.question("q3")!!, Response.Number("3e8")).correct)
        assertFalse(Grader.grade(b.question("q3")!!, Response.Number("2.9e8")).correct)
        // an absolute tolerance alone is not widened by the default 2% relative one
        assertTrue(Grader.grade(b.question("q4")!!, Response.Number("٢٠١٨")).correct)
        assertFalse(Grader.grade(b.question("q4")!!, Response.Number("2019")).correct)
        assertFalse(Grader.grade(b.question("q4")!!, Response.Number("2000")).correct)
        // numeric blanks compare by value: trailing zeros, Arabic digits and separator, Unicode minus
        assertTrue(Grader.grade(b.question("q6")!!, Response.Texts(listOf("٣٫٧", "−0.7"))).correct)
        assertTrue(Grader.grade(b.question("q6")!!, Response.Texts(listOf("3.70", "-٠٫٧٠"))).correct)
        assertFalse(Grader.grade(b.question("q6")!!, Response.Texts(listOf("3.7", "0.7"))).correct)
        // math symbols, primes and minus signs count; spacing around them does not
        assertEquals(ArabicText.normalize("س=٣"), ArabicText.normalize("س = 3"))
        assertEquals(ArabicText.normalize("−١/٦"), ArabicText.normalize("-1 / 6"))
        assertNotEquals(ArabicText.normalize("−1/6"), ArabicText.normalize("1/6"))
        assertNotEquals(ArabicText.normalize("ن'"), ArabicText.normalize("ن"))
        assertEquals(ArabicText.normalize("ن′"), ArabicText.normalize("ن'"))
        assertNotEquals(ArabicText.normalize("س ∪ ص"), ArabicText.normalize("س ∩ ص"))
        assertEquals(ArabicText.normalize("«الطاقة الحركية»."), ArabicText.normalize("طاقة حركية"))
        assertTrue(Grader.grade(b.question("r1")!!, Response.Bool(false)).correct)
        assertFalse(Grader.grade(b.question("r2")!!, Response.SelfAssessed("", false)).autoGraded)
    }

    @Test fun numbers() {
        assertEquals(12.5, ArabicText.parseNumber("١٢٫٥"))
        assertEquals(1.6e-19, ArabicText.parseNumber("1.6×10^-19"))
        assertEquals(-4.0, ArabicText.parseNumber("−4"))
        assertEquals(2.5, ArabicText.parseNumber("2,5"))
        assertEquals(1000.0, ArabicText.parseNumber("10^3"))
        assertNull(ArabicText.parseNumber("abc"))
        assertEquals("٩٫٠١٤ م", ArabicText.easternDigits("9.014 م"))
        assertEquals("نهاية. ١٢", ArabicText.easternDigits("نهاية. 12"))
        assertEquals(9.014, ArabicText.parseNumber(ArabicText.easternDigits("9.014")))
    }

    @Test fun richText() {
        val spans = RichText.parse("أ **ب** ==ج== \$ك_{١}\$ د\nهـ")
        assertTrue(spans.any { it is Span.Text && it.bold && it.text == "ب" })
        assertTrue(spans.any { it is Span.Text && it.highlight && it.text == "ج" })
        assertTrue(spans.any { it is Span.Math && it.tex == "ك_{١}" })
        assertTrue(spans.any { it is Span.Break })
    }

    @Test fun qmath() {
        val r = QMath.parse("ق = -\\frac{ء\\phi}{ء ز}")
        assertTrue(QMath.isRtl("ق = ك"))
        assertFalse(QMath.isRtl("E = mc^2"))
        assertTrue(r.items.any { it is MFrac })
        val s = QMath.parse("ع'_{١}").items.single()
        assertTrue(s is MScripts && s.sup != null && s.sub != null)
        assertEquals("E = m c^2", QMath.toPlain("E = m c^{2}").replace("  ", " "))
        assertTrue(QMath.parse("\\sqrt[3]{x}").items.single() is MSqrt)
        // never throws on garbage
        QMath.parse("}{\\frac{\\unknown ^_ \\")
    }

    @Test fun pageIndex() {
        val b = QBookParser(src).parse().book!!
        val idx = PageIndex(b)
        assertEquals(listOf("l1"), idx.lessonsFor(4).map { it.id })
        assertEquals(1, idx.scenesFor(4).size)
        assertEquals(listOf("q1"), idx.questionsFor(4).map { it.id })
        assertEquals(1, idx.blockFor(3, "l1")?.let { 1 })
    }

    @Test fun mathIsSpokenInArabic() {
        assertEquals("ع يساوي ١٠٠ على ٢٠ يساوي ٥", MathSpeech.spoken("ع = \\frac{١٠٠}{٢٠} = ٥"))
        assertEquals("طح يساوي ½ ك ع تربيع", MathSpeech.spoken("طح = ½ ك ع^{٢}"))
        assertEquals("الجذر التربيعي لـ 2 ء نق", MathSpeech.spoken("\\sqrt{2 ء نق}"))
        assertEquals("طول أ ب يساوي ٥", MathSpeech.spoken("\\lvert أ ب \\rvert = ٥"))
        assertEquals("القيمة المطلقة لـ -٣ يساوي ٣", MathSpeech.spoken("\\lvert -٣ \\rvert = ٣"))
        assertEquals("س يساوي ٢ ص يساوي ٣", MathSpeech.spoken("س = ٢ \\quad ص = ٣"))
        assertEquals("زاوية أ ب جـ", MathSpeech.spoken("\\measuredangle أ ب جـ"))
        assertEquals("لامدا يساوي هـ على ك ع", MathSpeech.spoken("\\lambda = \\frac{هـ}{ك ع}"))
    }

    @Test fun factorialAngle() {
        val row = QMath.parse("\\fact{ن - ر}")
        val acc = row.items.single() as MAccent
        assertEquals(AccentKind.FACT, acc.kind)
        assertEquals("ن − ر!", QMath.toPlain("\\fact{ن - ر}").replace(" ", " "))
        assertEquals("مضروب ٥", MathSpeech.spoken("\\fact{٥}"))
    }

    @Test fun chemicalFormulasAreDetected() {
        for (t in listOf("Fe_{2}O_{3}", "Fe^{3+}", "{}^{235}_{92}U", "He^{++}", "CaCO_{3(s)} \\xrightarrow{\\Delta} CaO", "NaCl", "H_{2}O"))
            assertTrue(QMath.isChemical(t), t)
        for (t in listOf("hf", "w_{o} = hf_{o}", "R_{H}", "I \\omega", "f < f_{o}", "ع = \\frac{ف}{ز}", "\\Delta H = -٢٨٥"))
            assertFalse(QMath.isChemical(t), t)
    }

    @Test fun arrowConditionsDoNotMakeChemistryRtl() {
        assertFalse(QMath.isRtl("N_{2} + 3H_{2} \\xrightleftharpoons[\\text{ضغط}]{\\text{حرارة}} 2NH_{3}"))
        assertFalse(QMath.isRtl("CaCO_{3} \\xrightarrow{\\text{حرارة}} CaO + CO_{2}"))
        assertTrue(QMath.isRtl("\\Delta H = -٢٨٥ \\text{ كيلوجول}"))
        assertTrue(QMath.isRtl("\\underset{س \\to ٢}{نها} د(س)"))
    }

    @Test fun mathSpeechReadsNewNotation() {
        assertEquals("توافيق ن و ر", MathSpeech.spoken("\\binom{ن}{ر}"))
        assertTrue(MathSpeech.spoken("\\underset{س \\to ٢}{نها} د(س)").startsWith("نها س إلى ٢"))
        assertTrue(MathSpeech.spoken("س < ٢").contains("أصغر من"))
        assertFalse(MathSpeech.spoken("\\begin{cases} س & س > ٠ \\\\ -س & س < ٠ \\end{cases}").contains("\\"))
        assertTrue(MathSpeech.spoken("N_{2} + 3H_{2} \\xrightleftharpoons[\\text{ضغط}]{\\text{حرارة}} 2NH_{3}").contains("يتزن مع"))
    }

    @Test fun qmathMathAndChemistryExtensions() {
        // piecewise function
        val cases = QMath.parse("د(س) = \\begin{cases} ٢س + ١ & ، س \\geq ٠ \\\\ س^{٢} & ، س < ٠ \\end{cases}")
        val fence = cases.items.last() as MRow
        assertEquals(MAtom("{", AtomKind.OPEN), fence.items.first())
        val t = fence.items[1] as MTable
        assertEquals(2, t.rows.size); assertEquals(2, t.rows[0].size); assertTrue(t.startAligned)
        // determinant and nested fraction in a cell
        val det = QMath.parse("\\begin{vmatrix} \\frac{1}{2} & 3 \\\\ 4 & 5 \\end{vmatrix} = 1").items.first() as MRow
        assertTrue(((det.items[1] as MTable).rows[0][0].items.single()) is MFrac)
        // binomial coefficient, limit under نها, catalyst over an arrow
        val binom = QMath.parse("\\binom{ن}{ر}").items.single() as MRow
        assertEquals(false, (binom.items[1] as MFrac).bar)
        val lim = QMath.parse("\\underset{س \\to ٢}{نها} د(س)").items.first() as MUnderOver
        assertEquals(MAtom("نها", AtomKind.ARABIC), lim.base); assertNotNull(lim.under)
        val cat = QMath.parse("N_2 + 3H_2 \\xrightarrow[\\text{حرارة}]{Fe} 2NH_3").items.first { it is MUnderOver } as MUnderOver
        assertEquals("⟶", (cat.base as MAtom).text); assertNotNull(cat.over); assertNotNull(cat.under)
        // symbols and the \left. delimiter
        assertEquals("⇌", (QMath.parse("\\rightleftharpoons").items.single() as MAtom).text)
        assertTrue(QMath.parse("\\left. س \\right|").items.none { it is MAtom && it.text == "." })
        assertEquals(AccentKind.LINE, (QMath.parse("\\overleftrightarrow{أب}").items.single() as MAccent).kind)
        assertEquals(AccentKind.ARC, (QMath.parse("\\overarc{أجـب}").items.single() as MAccent).kind)
    }

    @Test fun frontMatterIsNotNumbered() {
        val json = """
        { "format":"qbook", "formatVersion":"1.0", "id":"t.k", "version":"1", "language":"ar", "title":"ك",
          "units":[ {"id":"u0","kind":"front","title":"تقديم","lessons":[]},
                    {"id":"u1","title":"أ","lessons":[]},
                    {"id":"u5","number":5,"title":"ب","lessons":[]},
                    {"id":"u6","title":"ج","lessons":[]},
                    {"id":"app","kind":"back","number":9,"title":"ملحق","lessons":[]} ] }
        """
        val units = QBookParser(MapSource(mapOf("book.json" to json))).parse().book!!.units
        assertEquals(listOf(null, 1, 5, 6, null), units.map { it.number })
        assertEquals(listOf(true, false, false, false, true), units.map { it.isMatter })
    }

    @Test fun accentsAreSpoken() {
        assertEquals("ح يساوي ن ∪ ن بار", MathSpeech.spoken("ح = ن \\cup \\bar{ن}").replace("اتحاد", "∪"))
        assertTrue("القطعة أ ب" in MathSpeech.spoken("\\overline{أ ب} \\perp ل"))
        assertTrue("المستقيم ل" in MathSpeech.spoken("\\overleftrightarrow{ل}"))
        assertTrue("القوس أ ب" in MathSpeech.spoken("\\overarc{أ ب} = \\overarc{جـ د}"))
        assertTrue("المتجه و أ" in MathSpeech.spoken("\\overrightarrow{و أ} = ر"))
        assertTrue("ع بار" in MathSpeech.spoken("\\overline{ع}"))
        assertTrue("جـ بار" in MathSpeech.spoken("\\overline{جـ}"))
        assertTrue("بشحنة سالبة 2" in MathSpeech.spoken("Cr_{2}O_{7}^{2-}"), MathSpeech.spoken("Cr_{2}O_{7}^{2-}"))
        assertTrue("بشحنة موجبة 2" in MathSpeech.spoken("He^{++}"))
        assertTrue("أس" in MathSpeech.spoken("س^{-1}"))  // mathematics keeps exponents
        val ka = MathSpeech.spoken("[H_{3}O^{+}] = 1.8 \\times 10^{-5}")
        assertTrue("بشحنة موجبة" in ka && "أس -5" in ka, ka)  // a charge and an exponent in one formula
    }
}
