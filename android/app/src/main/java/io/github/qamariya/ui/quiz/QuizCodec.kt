// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.quiz

import io.github.qamariya.format.Book
import io.github.qamariya.format.QuizItem
import io.github.qamariya.format.Response
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.intOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.put

/** Stores quiz items and responses so that past attempts can be reviewed exactly as they were taken. */
object QuizCodec {
    private val json = Json { ignoreUnknownKeys = true }

    private fun ints(l: List<Int>) = JsonArray(l.map { JsonPrimitive(it) })
    private fun JsonElement?.intList(): List<Int> = (this as? JsonArray)?.mapNotNull { it.jsonPrimitive.intOrNull }.orEmpty()

    fun encodeItems(items: List<QuizItem>): String = buildJsonArray {
        items.forEach { add(buildJsonObject { put("q", it.question.id); put("c", ints(it.choiceOrder)); put("o", ints(it.orderStart)); put("m", ints(it.matchRightOrder)) }) }
    }.toString()

    fun decodeItems(book: Book, s: String): List<QuizItem> = runCatching {
        json.parseToJsonElement(s).jsonArray.mapNotNull { el ->
            val o = el.jsonObject
            val q = book.question(o["q"]?.jsonPrimitive?.content ?: return@mapNotNull null) ?: return@mapNotNull null
            fun valid(l: List<Int>, n: Int) = l.size == n && l.toSet() == (0 until n).toSet()
            val c = o["c"].intList().takeIf { valid(it, q.choices.size) } ?: q.choices.indices.toList()
            val ord = o["o"].intList().takeIf { valid(it, q.items.size) } ?: q.items.indices.toList()
            val m = o["m"].intList().takeIf { valid(it, q.pairs.size) } ?: q.pairs.indices.toList()
            QuizItem(q, c, ord, m)
        }
    }.getOrDefault(emptyList())

    fun encode(r: Response?): String? = when (r) {
        null -> null
        is Response.Choice -> buildJsonObject { put("t", "choice"); put("v", r.index) }
        is Response.Choices -> buildJsonObject { put("t", "choices"); put("v", ints(r.indexes.sorted())) }
        is Response.Bool -> buildJsonObject { put("t", "bool"); put("v", r.value) }
        is Response.Texts -> buildJsonObject { put("t", "texts"); put("v", JsonArray(r.values.map { JsonPrimitive(it) })) }
        is Response.Number -> buildJsonObject { put("t", "num"); put("v", r.text) }
        is Response.Order -> buildJsonObject { put("t", "order"); put("v", ints(r.order)) }
        is Response.Match -> buildJsonObject { put("t", "match"); put("v", JsonObject(r.map.entries.associate { it.key.toString() to JsonPrimitive(it.value) })) }
        is Response.SelfAssessed -> buildJsonObject { put("t", "self"); put("v", r.text); put("c", r.correct) }
    }?.toString()

    fun decode(s: String?): Response? = if (s == null) null else runCatching {
        val o = json.parseToJsonElement(s).jsonObject
        val v = o["v"]
        when (o["t"]?.jsonPrimitive?.content) {
            "choice" -> Response.Choice(v!!.jsonPrimitive.intOrNull!!)
            "choices" -> Response.Choices(v.intList().toSet())
            "bool" -> Response.Bool(v!!.jsonPrimitive.booleanOrNull!!)
            "texts" -> Response.Texts((v as JsonArray).map { it.jsonPrimitive.content })
            "num" -> Response.Number(v!!.jsonPrimitive.content)
            "order" -> Response.Order(v.intList())
            "match" -> Response.Match((v as JsonObject).entries.mapNotNull { (k, x) -> k.toIntOrNull()?.let { kk -> x.jsonPrimitive.intOrNull?.let { kk to it } } }.toMap())
            "self" -> Response.SelfAssessed(v!!.jsonPrimitive.content, o["c"]?.jsonPrimitive?.booleanOrNull == true)
            else -> null
        }
    }.getOrNull()
}
