// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

/** QMath abstract syntax tree (SPEC §6.2). Layout and drawing live in the app. */
sealed interface MNode

data class MRow(val items: List<MNode>) : MNode

enum class AtomKind { ARABIC, LATIN, NUMBER, OPERATOR, FUNCTION, SYMBOL, TEXT, OPEN, CLOSE, PUNCT }

data class MAtom(val text: String, val kind: AtomKind) : MNode

/** A fraction; `bar = false` stacks without a rule (binomial coefficients). */
data class MFrac(val num: MRow, val den: MRow, val bar: Boolean = true) : MNode

data class MSqrt(val body: MRow, val index: MRow?) : MNode

data class MScripts(val base: MNode, val sup: MRow?, val sub: MRow?) : MNode

/** FACT is the factorial angle printed in Arabic textbooks: an underline with a stroke on the start side. */
enum class AccentKind { VEC, BAR, HAT, DOT, LINE, FACT, ARC }

data class MAccent(val body: MRow, val kind: AccentKind) : MNode

data class MSpace(val em: Float) : MNode

/** `base` with material centred above and/or below it (\overset, \underset, \xrightarrow, limits under «نها»). */
data class MUnderOver(val base: MNode, val over: MRow?, val under: MRow?) : MNode

/** A grid of cells (cases, matrix). `startAligned` aligns cells to the reading start (cases); otherwise centred. */
data class MTable(val rows: List<List<MRow>>, val startAligned: Boolean) : MNode

object QMath {
    private val SYMBOLS = mapOf(
        "alpha" to "α", "beta" to "β", "gamma" to "γ", "delta" to "δ", "epsilon" to "ε", "varepsilon" to "ε", "zeta" to "ζ",
        "eta" to "η", "theta" to "θ", "vartheta" to "ϑ", "iota" to "ι", "kappa" to "κ", "lambda" to "λ", "mu" to "μ", "nu" to "ν",
        "xi" to "ξ", "pi" to "π", "rho" to "ρ", "sigma" to "σ", "tau" to "τ", "upsilon" to "υ", "phi" to "ϕ", "varphi" to "φ",
        "chi" to "χ", "psi" to "ψ", "omega" to "ω", "Gamma" to "Γ", "Delta" to "Δ", "Theta" to "Θ", "Lambda" to "Λ", "Xi" to "Ξ",
        "Pi" to "Π", "Sigma" to "Σ", "Upsilon" to "Υ", "Phi" to "Φ", "Psi" to "Ψ", "Omega" to "Ω", "hbar" to "ħ", "ell" to "ℓ",
        "infty" to "∞", "partial" to "∂", "nabla" to "∇", "sum" to "∑", "int" to "∫", "prime" to "′", "degree" to "°", "circ" to "°",
        "angle" to "∠", "perp" to "⊥", "parallel" to "∥", "triangle" to "△", "therefore" to "∴", "because" to "∵",
        "cdots" to "⋯", "ldots" to "…", "dots" to "…", "forall" to "∀", "exists" to "∃", "star" to "⋆", "ast" to "∗", "bullet" to "•",
        "uparrow" to "↑", "downarrow" to "↓", "lvert" to "|", "rvert" to "|", "square" to "□",
        "emptyset" to "∅", "varnothing" to "∅", "prod" to "∏", "bigcup" to "⋃", "bigcap" to "⋂", "aleph" to "ℵ",
        "Box" to "□", "blacksquare" to "■", "checkmark" to "✓", "dagger" to "†", "measuredangle" to "∡", "smallint" to "∫",
    )
    private val OPERATORS = mapOf(
        "times" to "×", "cdot" to "·", "div" to "÷", "pm" to "±", "mp" to "∓", "approx" to "≈", "neq" to "≠", "ne" to "≠",
        "leq" to "≤", "le" to "≤", "geq" to "≥", "ge" to "≥", "ll" to "≪", "gg" to "≫", "propto" to "∝", "to" to "→",
        "rightarrow" to "→", "leftarrow" to "←", "Rightarrow" to "⇒", "leftrightarrow" to "↔", "Leftrightarrow" to "⇔",
        "equiv" to "≡", "sim" to "∼", "simeq" to "≃", "in" to "∈", "notin" to "∉", "subset" to "⊂", "cup" to "∪", "cap" to "∩",
        "neg" to "¬", "land" to "∧", "lor" to "∨", "oplus" to "⊕", "otimes" to "⊗",
        "rightleftharpoons" to "⇌", "leftrightharpoons" to "⇋", "longrightarrow" to "⟶", "longleftarrow" to "⟵",
        "Longrightarrow" to "⟹", "Longleftarrow" to "⟸", "Leftarrow" to "⇐", "gets" to "←", "implies" to "⟹", "iff" to "⟺",
        "longleftrightarrow" to "⟷", "Longleftrightarrow" to "⟺", "mapsto" to "↦", "nearrow" to "↗", "searrow" to "↘",
        "supset" to "⊃", "subseteq" to "⊆", "supseteq" to "⊇", "nsubseteq" to "⊈", "ni" to "∋",
        "setminus" to "∖", "cong" to "≅", "mid" to "∣", "nmid" to "∤", "nparallel" to "∦", "asymp" to "≍", "doteq" to "≐",
        "lessgtr" to "≶", "leqslant" to "≤", "geqslant" to "≥", "nless" to "≮", "ngtr" to "≯", "odot" to "⊙", "wedge" to "∧", "vee" to "∨",
    )
    /**
     * Relations and horizontal arrows are written in their logical (meaning) form; a right-to-left expression shows
     * them mirrored, as Unicode's bidi mirroring and Arabic textbooks do: `س < ٢` is drawn «٢ > س», `ن \in ص` as «ص ∋ ن».
     */
    val RTL_MIRROR = mapOf(
        "→" to "←", "←" to "→", "⇒" to "⇐", "⇐" to "⇒", "⟶" to "⟵", "⟵" to "⟶", "⟹" to "⟸", "⟸" to "⟹",
        "⇌" to "⇋", "⇋" to "⇌", "↦" to "↤", "↗" to "↖", "↘" to "↙",
        "<" to ">", ">" to "<", "≤" to "≥", "≥" to "≤", "≪" to "≫", "≫" to "≪", "≮" to "≯", "≯" to "≮", "≶" to "≷",
        "∈" to "∋", "∋" to "∈", "∉" to "∌", "⊂" to "⊃", "⊃" to "⊂", "⊆" to "⊇", "⊇" to "⊆", "⊈" to "⊉",
    )
    private val FUNCTIONS = setOf("sin", "cos", "tan", "cot", "sec", "csc", "log", "ln", "exp", "lim", "max", "min", "sinh", "cosh", "tanh",
        "arcsin", "arccos", "arctan", "det", "deg", "gcd", "sgn")
    private val SPACES = mapOf("," to 0.17f, ";" to 0.28f, ":" to 0.22f, "!" to -0.1f, "quad" to 1f, "qquad" to 2f, " " to 0.25f)
    private const val OP_CHARS = "+-=<>×÷±∓≈≠≤≥→←⇒∝·−*/"

    fun isArabicLetter(c: Char): Boolean = c in 'ء'..'ي' || c in 'ٮ'..'ۓ' || c == 'ە' || c in 'ۺ'..'ۿ' || c in 'ݐ'..'ݿ' || c == 'ـ' || c in 'ً'..'ٟ'
    fun isArabicDigit(c: Char): Boolean = c in '٠'..'٩' || c in '۰'..'۹'
    private fun isDigit(c: Char) = c in '0'..'9' || isArabicDigit(c)

    /** Arabic letters or Arabic-Indic digits → laid out right-to-left. */
    /**
     * A formula is right-to-left when it contains an Arabic letter or digit. Reaction conditions written over and under
     * an arrow (`\xrightarrow[\text{ضغط}]{\text{حرارة}}`) do not count: they do not change a Latin chemical equation's direction.
     */
    fun isRtl(tex: String): Boolean = withoutArrowConditions(tex).any { isArabicLetter(it) || isArabicDigit(it) }

    private val CHEMISTRY = Regex(
        """\((?:s|l|g|aq)\)|\\x?(?:rightarrow|rightleftharpoons|longrightarrow|uparrow|downarrow)\b|\{\}\^|""" +
            """[A-Z][a-z]?_\{?\d|[A-Z][a-z]?\^\{?\d*[+\-]|""" +
            """(?<![A-Za-z\\])(?:He|Li|Be|Ne|Na|Mg|Al|Si|Cl|Ar|Ca|Ti|Cr|Mn|Fe|Co|Ni|Cu|Zn|Br|Kr|Ag|Sn|Ba|Pt|Au|Hg|Pb|Ra|Rn|Th)(?![a-z])"""
    )

    /**
     * True for a left-to-right chemical formula or nuclear equation (`Fe_{2}O_{3}`, `Fe^{3+}`, `{}^{235}_{92}U`,
     * a state symbol or a reaction arrow). Their element symbols are drawn upright, unlike italic variables such as `hf`.
     */
    fun isChemical(tex: String): Boolean = !isRtl(tex) && CHEMISTRY.containsMatchIn(tex)

    private fun withoutArrowConditions(tex: String): String {
        if (!tex.contains("\\x")) return tex
        val sb = StringBuilder()
        var i = 0
        while (i < tex.length) {
            if (tex.startsWith("\\x", i) && i + 2 < tex.length && tex[i + 2].isLetter()) {
                var j = i + 2
                while (j < tex.length && tex[j].isLetter()) j++
                sb.append(tex, i, j)
                while (j < tex.length && tex[j] == ' ') j++
                // skip an optional [..] and one {..}, honouring nested braces
                for ((open, close) in listOf('[' to ']', '{' to '}')) {
                    if (j < tex.length && tex[j] == open) {
                        var depth = 0
                        while (j < tex.length) {
                            val c = tex[j]
                            if (c == '{' || (open == '[' && c == '[')) depth++
                            if (c == '}' || (open == '[' && c == ']')) depth--
                            j++
                            if (depth == 0) break
                        }
                        while (j < tex.length && tex[j] == ' ') j++
                    }
                }
                i = j
            } else { sb.append(tex[i]); i++ }
        }
        return sb.toString()
    }

    fun parse(tex: String): MRow = Parser(tex).parseAll()

    /** A readable linear form (for accessibility and plain-text export). */
    fun toPlain(tex: String): String = buildString { plain(parse(tex), this) }.replace(Regex("\\s+"), " ").trim()

    private fun plain(n: MNode, sb: StringBuilder) {
        when (n) {
            is MRow -> n.items.forEach { plain(it, sb) }
            is MAtom -> { if (n.kind == AtomKind.OPERATOR) sb.append(' ').append(n.text).append(' ') else sb.append(n.text) }
            is MFrac -> { sb.append('('); plain(n.num, sb); sb.append(")/("); plain(n.den, sb); sb.append(')') }
            is MSqrt -> { sb.append("√("); plain(n.body, sb); sb.append(')') }
            is MScripts -> { plain(n.base, sb); n.sub?.let { sb.append('_'); plain(it, sb) }; n.sup?.let { sb.append('^'); plain(it, sb) } }
            is MAccent -> { plain(n.body, sb); if (n.kind == AccentKind.FACT) sb.append('!') }
            is MSpace -> sb.append(' ')
            is MUnderOver -> { plain(n.base, sb); n.under?.let { sb.append('_'); plain(it, sb) }; n.over?.let { sb.append('^'); plain(it, sb) } }
            is MTable -> n.rows.forEachIndexed { r, cells -> if (r > 0) sb.append("; "); cells.forEachIndexed { c, cell -> if (c > 0) sb.append("، "); plain(cell, sb) } }
        }
    }

    private class Parser(val s: String) {
        var i = 0

        fun parseAll(): MRow {
            val r = parseRow(stopAt = null)
            return r
        }

        private fun peek(): Char? = s.getOrNull(i)

        fun parseRow(stopAt: Char?): MRow {
            val items = ArrayList<MNode>()
            while (i < s.length) {
                val c = s[i]
                if (stopAt != null && c == stopAt) break
                if (c == '}' && stopAt == null) { i++; continue } // stray brace
                if (c == '^' || c == '_') {
                    i++
                    val arg = parseArg()
                    val prev = items.removeLastOrNull() ?: MAtom("", AtomKind.TEXT)
                    items += attach(prev, if (c == '^') arg else null, if (c == '_') arg else null)
                    continue
                }
                if (c == '\'') {
                    i++
                    val prev = items.removeLastOrNull() ?: MAtom("", AtomKind.TEXT)
                    items += attach(prev, MRow(listOf(MAtom("′", AtomKind.SYMBOL))), null)
                    continue
                }
                val node = parsePrimary() ?: continue
                items += node
            }
            return MRow(collapseSpaces(items))
        }

        private fun collapseSpaces(items: List<MNode>): List<MNode> {
            val out = ArrayList<MNode>()
            for (n in items) {
                if (n is MSpace && n.em == 0.25f && (out.isEmpty() || out.last() is MSpace)) continue
                out += n
            }
            while (out.isNotEmpty() && out.last() is MSpace && (out.last() as MSpace).em == 0.25f) out.removeAt(out.size - 1)
            return out
        }

        private fun attach(prev: MNode, sup: MRow?, sub: MRow?): MNode = when {
            prev is MScripts && sup != null && prev.sup == null -> prev.copy(sup = sup)
            prev is MScripts && sub != null && prev.sub == null -> prev.copy(sub = sub)
            prev is MScripts && sup != null && prev.sup != null && prev.sup.items.lastOrNull() == MAtom("′", AtomKind.SYMBOL) ->
                prev.copy(sup = MRow(prev.sup.items + sup.items))
            else -> MScripts(prev, sup, sub)
        }

        /** Script / command argument: a {group} or a single token. */
        private fun parseArg(): MRow {
            while (peek() == ' ') i++
            val c = peek() ?: return MRow(emptyList())
            if (c == '{') { i++; val r = parseRow('}'); if (peek() == '}') i++; return r }
            val n = parsePrimary() ?: return MRow(emptyList())
            return MRow(listOf(n))
        }

        private fun parsePrimary(): MNode? {
            val c = s[i]
            when {
                c == '{' -> { i++; val r = parseRow('}'); if (peek() == '}') i++; return r }
                c.isWhitespace() -> { while (i < s.length && s[i].isWhitespace()) i++; return MSpace(0.25f) }
                c == '\\' -> return parseCommand()
                isDigit(c) -> {
                    val st = i
                    while (i < s.length && (isDigit(s[i]) || ((s[i] == '.' || s[i] == '٫' || s[i] == ',') && i + 1 < s.length && isDigit(s[i + 1]) && i > st))) i++
                    return MAtom(s.substring(st, i), AtomKind.NUMBER)
                }
                isArabicLetter(c) -> {
                    val st = i
                    while (i < s.length && isArabicLetter(s[i])) i++
                    return MAtom(s.substring(st, i), AtomKind.ARABIC)
                }
                c in 'a'..'z' || c in 'A'..'Z' -> {
                    val st = i
                    while (i < s.length && (s[i] in 'a'..'z' || s[i] in 'A'..'Z')) i++
                    val w = s.substring(st, i)
                    return MAtom(w, if (w in FUNCTIONS) AtomKind.FUNCTION else AtomKind.LATIN)
                }
                c == '(' || c == '[' -> { i++; return MAtom(c.toString(), AtomKind.OPEN) }
                c == ')' || c == ']' -> { i++; return MAtom(c.toString(), AtomKind.CLOSE) }
                c == '|' -> { i++; return MAtom("|", AtomKind.SYMBOL) }
                c in OP_CHARS -> { i++; return MAtom(if (c == '-') "−" else if (c == '*') "×" else c.toString(), AtomKind.OPERATOR) }
                c == '،' || c == ',' || c == ';' || c == '؛' || c == ':' || c == '.' -> { i++; return MAtom(c.toString(), AtomKind.PUNCT) }
                c == '}' -> { i++; return null }
                else -> { i++; return MAtom(c.toString(), AtomKind.SYMBOL) }
            }
        }

        private fun parseCommand(): MNode? {
            i++ // backslash
            if (i >= s.length) return null
            val c = s[i]
            if (!c.isLetter()) {
                i++
                return when (c) {
                    '{' -> MAtom("{", AtomKind.OPEN)
                    '}' -> MAtom("}", AtomKind.CLOSE)
                    '$' -> MAtom("$", AtomKind.SYMBOL)
                    '%' -> MAtom("%", AtomKind.SYMBOL)
                    '\\' -> MSpace(0.5f)
                    '|' -> MAtom("‖", AtomKind.SYMBOL)
                    else -> SPACES[c.toString()]?.let { MSpace(it) }
                }
            }
            val st = i
            while (i < s.length && s[i].isLetter() && s[i] < '\u0080') i++
            val name = s.substring(st, i)
            return when (name) {
                "frac", "dfrac", "tfrac", "cfrac" -> MFrac(parseArg(), parseArg())
                "binom", "dbinom", "tbinom" -> MRow(listOf(MAtom("(", AtomKind.OPEN), MFrac(parseArg(), parseArg(), bar = false), MAtom(")", AtomKind.CLOSE)))
                "overset", "stackrel" -> { val over = parseArg(); MUnderOver(parseArg().let { it.items.singleOrNull() ?: it }, over, null) }
                "underset" -> { val under = parseArg(); MUnderOver(parseArg().let { it.items.singleOrNull() ?: it }, null, under) }
                "xrightarrow", "xleftarrow", "xrightleftharpoons", "xRightarrow" -> {
                    var under: MRow? = null
                    if (peek() == '[') { i++; under = parseRow(']'); if (peek() == ']') i++ }
                    val over = parseArg()
                    val arrow = when (name) { "xrightarrow" -> "⟶"; "xleftarrow" -> "⟵"; "xRightarrow" -> "⟹"; else -> "⇌" }
                    MUnderOver(MAtom(arrow, AtomKind.OPERATOR), over.takeIf { it.items.isNotEmpty() }, under)
                }
                "overleftrightarrow" -> MAccent(parseArg(), AccentKind.LINE)
                "fact" -> MAccent(parseArg(), AccentKind.FACT)
                "widehat" -> MAccent(parseArg(), AccentKind.HAT)
                "overarc", "overparen", "wideparen" -> MAccent(parseArg(), AccentKind.ARC)
                "begin" -> parseEnvironment()
                "sqrt" -> {
                    var index: MRow? = null
                    if (peek() == '[') { i++; index = parseRow(']'); if (peek() == ']') i++ }
                    MSqrt(parseArg(), index)
                }
                "vec", "overrightarrow" -> MAccent(parseArg(), AccentKind.VEC)
                "bar", "overline" -> MAccent(parseArg(), AccentKind.BAR)
                "hat" -> MAccent(parseArg(), AccentKind.HAT)
                "dot" -> MAccent(parseArg(), AccentKind.DOT)
                "text", "mathrm", "textrm", "mbox" -> {
                    while (peek() == ' ') i++
                    if (peek() == '{') {
                        i++
                        val st2 = i
                        var depth = 1
                        while (i < s.length && depth > 0) { if (s[i] == '{') depth++ else if (s[i] == '}') depth--; if (depth > 0) i++ }
                        val t = s.substring(st2, i)
                        if (peek() == '}') i++
                        MAtom(t, AtomKind.TEXT)
                    } else null
                }
                "mathbf", "boldsymbol", "mathit", "underline" -> parseArg()
                "left", "right" -> { while (peek() == ' ') i++; if (peek() == '.') i++; null } // \left. = no delimiter
                "big", "Big", "bigg", "Bigg", "bigl", "bigr", "Bigl", "Bigr", "displaystyle", "textstyle", "limits", "nolimits" -> null
                "end" -> { parseArg(); null } // stray \end
                "operatorname" -> parseArg().let { r -> MAtom(r.items.joinToString("") { (it as? MAtom)?.text ?: "" }, AtomKind.FUNCTION) }
                in FUNCTIONS -> MAtom(name, AtomKind.FUNCTION)
                in OPERATORS -> MAtom(OPERATORS.getValue(name), AtomKind.OPERATOR)
                in SYMBOLS -> MAtom(SYMBOLS.getValue(name), AtomKind.SYMBOL)
                in SPACES -> MSpace(SPACES.getValue(name))
                else -> MAtom(name, AtomKind.TEXT) // unknown command: show its name instead of failing
            }
        }

        /** `\begin{env} a & b \\ c & d \end{env}` for cases, matrix, pmatrix, bmatrix, vmatrix, Bmatrix, array, aligned. */
        private fun parseEnvironment(): MNode? {
            val env = parseArg().items.joinToString("") { (it as? MAtom)?.text ?: "" }
            if (env == "array") { while (peek() == ' ') i++; if (peek() == '{') parseArg() } // column spec is ignored
            // find the matching \end{env}, allowing nested environments
            var depth = 1
            var j = i
            val bodyStart = i
            var bodyEnd = s.length
            while (j < s.length) {
                if (s.startsWith("\\begin", j)) { depth++; j += 6; continue }
                if (s.startsWith("\\end", j)) {
                    depth--
                    if (depth == 0) { bodyEnd = j; j += 4; break }
                    j += 4; continue
                }
                j++
            }
            i = j
            if (depth == 0) { while (peek() == ' ') i++; if (peek() == '{') { while (i < s.length && s[i] != '}') i++; if (peek() == '}') i++ } }
            val rows = splitTop(s.substring(bodyStart, bodyEnd), "\\\\").map { r -> splitTop(r, "&").map { Parser(it.trim()).parseAll() } }
                .filter { r -> r.any { it.items.isNotEmpty() } }
            val table = MTable(rows, startAligned = env == "cases" || env == "aligned" || env == "array")
            fun fence(open: String, close: String?) = MRow(listOfNotNull(MAtom(open, AtomKind.OPEN), table, close?.let { MAtom(it, AtomKind.CLOSE) }))
            return when (env) {
                "cases" -> fence("{", null)
                "pmatrix" -> fence("(", ")")
                "bmatrix" -> fence("[", "]")
                "Bmatrix" -> fence("{", "}")
                "vmatrix" -> fence("|", "|")
                else -> table
            }
        }

        /** Splits at a separator that is outside braces and outside nested environments. */
        private fun splitTop(body: String, sep: String): List<String> {
            val out = ArrayList<String>()
            var depth = 0
            var env = 0
            var st = 0
            var k = 0
            while (k < body.length) {
                when {
                    body.startsWith("\\begin", k) -> { env++; k += 6 }
                    body.startsWith("\\end", k) -> { env--; k += 4 }
                    body[k] == '\\' && sep == "&" && k + 1 < body.length -> k += 2 // escaped char, e.g. \&
                    body[k] == '{' -> { depth++; k++ }
                    body[k] == '}' -> { depth--; k++ }
                    depth == 0 && env == 0 && body.startsWith(sep, k) -> { out += body.substring(st, k); k += sep.length; st = k }
                    else -> k++
                }
            }
            out += body.substring(st)
            return out
        }
    }
}
