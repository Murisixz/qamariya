// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

/**
 * Turns a QMath formula into text a screen reader can speak in Arabic
 * ("ع = ١٠٠ على ٢٠"), instead of the raw markup ("\frac{١٠٠}{٢٠}").
 */
object MathSpeech {
    private val NAMES = mapOf(
        "alpha" to "ألفا", "beta" to "بيتا", "gamma" to "غاما", "delta" to "دلتا", "Delta" to "دلتا", "epsilon" to "إبسلون",
        "varepsilon" to "إبسلون", "theta" to "ثيتا", "lambda" to "لامدا", "mu" to "ميو", "nu" to "نيو", "pi" to "باي",
        "rho" to "رو", "sigma" to "سيغما", "Sigma" to "مجموع", "sum" to "مجموع", "tau" to "تاو", "phi" to "فاي", "varphi" to "فاي",
        "Phi" to "فاي", "omega" to "أوميغا", "Omega" to "أوم", "psi" to "بساي", "chi" to "كاي", "eta" to "إيتا", "hbar" to "إتش بار",
        "times" to " ضرب ", "cdot" to " ضرب ", "div" to " قسمة ", "pm" to " زائد أو ناقص ", "approx" to " يساوي تقريباً ",
        "neq" to " لا يساوي ", "ne" to " لا يساوي ", "leq" to " أصغر من أو يساوي ", "le" to " أصغر من أو يساوي ",
        "geq" to " أكبر من أو يساوي ", "ge" to " أكبر من أو يساوي ", "propto" to " يتناسب مع ", "to" to " إلى ",
        "rightarrow" to " يعطي ", "Rightarrow" to " إذن ", "infty" to "ما لا نهاية", "degree" to " درجة", "circ" to " درجة",
        "partial" to "تفاضل جزئي", "int" to "تكامل", "angle" to "زاوية", "measuredangle" to "زاوية", "quad" to " ", "qquad" to " ", "forall" to " لكل ", "mapsto" to " يقابل ", "square" to " مربع فارغ ", "bullet" to " نقطة ", "nparallel" to " لا يوازي ", "land" to " و ", "nsubseteq" to " ليست جزئية من ", "log" to " لو ", "prime" to " شرطة ", "Big" to "", "big" to "", "Bigg" to "", "perp" to " عمودي على ",
        "lim" to "نهاية", "in" to " ينتمي إلى ", "notin" to " لا ينتمي إلى ", "ni" to " يحوي العنصر ", "subset" to " مجموعة جزئية من ",
        "subseteq" to " مجموعة جزئية من ", "supset" to " تحوي ", "cap" to " تقاطع ", "cup" to " اتحاد ", "emptyset" to "المجموعة الخالية",
        "varnothing" to "المجموعة الخالية", "setminus" to " فرق ", "parallel" to " يوازي ", "triangle" to "مثلث", "cong" to " يطابق ",
        "sim" to " يشابه ", "equiv" to " يكافئ ", "therefore" to " إذن ", "because" to " لأن ", "iff" to " إذا وفقط إذا ",
        "Leftrightarrow" to " إذا وفقط إذا ", "implies" to " إذن ", "longrightarrow" to " يعطي ", "leftarrow" to " يعطي ",
        "rightleftharpoons" to " يتزن مع ", "leftrightharpoons" to " يتزن مع ", "uparrow" to " يتصاعد غازاً ", "downarrow" to " يترسب ",
        "prod" to "حاصل ضرب", "ldots" to " إلخ ", "cdots" to " إلخ ", "dots" to " إلخ ", "mid" to " بشرط ", "lt" to " أصغر من ", "gt" to " أكبر من ",
    )
    private val SUPER = mapOf("2" to " تربيع", "٢" to " تربيع", "3" to " تكعيب", "٣" to " تكعيب")

    /** An ion charge: ^{2-}, ^{3+}, ^{+}, ^{++}, ^- (not an exponent such as 10^{-5}). */
    private val CHARGE = Regex("""\^(?:\{([0-9]*)([+\-−]+)\}|()([+\-−]))""")

    fun spoken(tex: String): String {
        // A radical dot (OH•) is not an exponent.
        var s = tex.replace("^{\\bullet}", " جذر حر ").replace("^\\bullet", " جذر حر ")
        if (QMath.isChemical(tex)) s = CHARGE.replace(s) {
            val signs = it.groupValues[2].ifEmpty { it.groupValues[4] }
            val n = it.groupValues[1].ifEmpty { signs.length.takeIf { k -> k > 1 }?.toString() ?: "" }
            val sign = if (signs.first() == '+') "موجبة" else "سالبة"
            " بشحنة $sign $n "
        }
        s = s.replace(Regex("""\\begin\{(?:p|b|B|v)?matrix\}"""), " المصفوفة ").replace(Regex("""\\begin\{(?:cases|aligned|array)\}(\{[^{}]*\})?"""), " ")
            .replace(Regex("""\\end\{[a-zA-Z]+\}"""), " ").replace("\\\\", "، ").replace("&", " ")
        repeat(4) {
            s = Regex("""\\[dt]?binom\{([^{}]*)\}\{([^{}]*)\}""").replace(s) { "توافيق ${it.groupValues[1]} و ${it.groupValues[2]}" }
            s = Regex("""\\(?:underset|overset|stackrel)\{([^{}]*)\}\{([^{}]*)\}""").replace(s) { "${it.groupValues[2]} ${it.groupValues[1]}" }
            s = Regex("""\\x(?:right|left)arrow(?:\[([^\]]*)\])?\{([^{}]*)\}""").replace(s) { " يعطي بوجود ${it.groupValues[2]} ${it.groupValues[1]} " }
            s = Regex("""\\xrightleftharpoons(?:\[([^\]]*)\])?\{([^{}]*)\}""").replace(s) { " يتزن مع بوجود ${it.groupValues[2]} ${it.groupValues[1]} " }
            // Accents carry meaning: z̄ (conjugate) or B̄ (complement) differ from z and B, ↔AB is a line, →OA a vector.
            s = Regex("""\\overleftrightarrow\{([^{}]*)\}""").replace(s) { " المستقيم ${it.groupValues[1]} " }
            s = Regex("""\\(?:overrightarrow|vec)\{([^{}]*)\}""").replace(s) { " المتجه ${it.groupValues[1]} " }
            s = Regex("""\\widehat\{([^{}]*)\}""").replace(s) { " الزاوية ${it.groupValues[1]} " }
            s = Regex("""\\(?:overarc|overparen|wideparen)\{([^{}]*)\}""").replace(s) { " القوس ${it.groupValues[1]} " }
            s = Regex("""\\overline\{([^{}]*)\}""").replace(s) {
                val x = it.groupValues[1]
                if (x.count { c -> c.isLetter() && c != 'ـ' } >= 2) " القطعة $x " else " $x بار "
            }
            s = Regex("""\\bar\{([^{}]*)\}""").replace(s) { " ${it.groupValues[1]} بار " }
            s = Regex("""\\hat\{([^{}]*)\}""").replace(s) { " ${it.groupValues[1]} هات " }
            s = Regex("""\\dot\{([^{}]*)\}""").replace(s) { " ${it.groupValues[1]} نقطة " }
            s = Regex("""\\fact\{([^{}]*)\}""").replace(s) { "مضروب ${it.groupValues[1]}" }
            s = Regex("""\\frac\{([^{}]*)\}\{([^{}]*)\}""").replace(s) { "${it.groupValues[1]} على ${it.groupValues[2]}" }
            s = Regex("""\\sqrt\[([^\]]*)\]\{([^{}]*)\}""").replace(s) { "الجذر ${it.groupValues[1]} لـ ${it.groupValues[2]}" }
            s = Regex("""\\sqrt\{([^{}]*)\}""").replace(s) { "الجذر التربيعي لـ ${it.groupValues[1]}" }
            s = Regex("""\\(?:text|mathrm|mathbf|operatorname)\{([^{}]*)\}""").replace(s) { it.groupValues[1] }
            s = Regex("""\^\{([^{}]*)\}""").replace(s) { SUPER[it.groupValues[1]] ?: " أس ${it.groupValues[1]}" }
            s = Regex("""_\{([^{}]*)\}""").replace(s) { it.groupValues[1] }
        }
        s = Regex("""\^(\S)""").replace(s) { SUPER[it.groupValues[1]] ?: " أس ${it.groupValues[1]}" }
        s = Regex("""_(\S)""").replace(s) { it.groupValues[1] }
        // |أ ب| between two point names is a segment's length; anything else is an absolute value.
        s = Regex("""\\lvert(.*?)\\rvert""").replace(s) {
            val x = it.groupValues[1].trim()
            if (x.isNotEmpty() && x.all { c -> c.isLetter() || c == ' ' } && x.count { c -> c.isLetter() && c != 'ـ' } >= 2) " طول $x "
            else " القيمة المطلقة لـ $x "
        }
        s = Regex("""\\([A-Za-z]+)""").replace(s) { NAMES[it.groupValues[1]] ?: it.groupValues[1] }
        s = s.replace("\\,", " ").replace("\\;", " ").replace("\\ ", " ").replace("\\left", "").replace("\\right", "")
        s = s.replace(Regex("[{}\\\\]"), "").replace("=", " يساوي ").replace("−", " ناقص ")
            .replace("≤", " أصغر من أو يساوي ").replace("≥", " أكبر من أو يساوي ").replace("<", " أصغر من ").replace(">", " أكبر من ")
        return s.replace(Regex("\\s+"), " ").trim()
    }
}
