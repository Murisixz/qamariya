// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.data

import android.net.Uri
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Runs one import at a time and exposes its state to whichever screen is showing. */
class ImportController(private val scope: CoroutineScope, private val importer: BookImporter, private val books: BookRepository) {
    sealed interface State {
        data object Idle : State
        data class Running(val progress: Float, val stage: String) : State
        data class Done(val result: ImportResult) : State
        data class Failed(val message: String, val details: List<String>) : State
    }

    private val _state = MutableStateFlow<State>(State.Idle)
    val state: StateFlow<State> = _state.asStateFlow()
    private var job: Job? = null

    fun start(uri: Uri) {
        if (_state.value is State.Running) return
        _state.value = State.Running(0f, "جارٍ قراءة الملف…")
        job = scope.launch {
            try {
                val staged = importer.import(uri) { p ->
                    _state.value = State.Running(p * 0.9f, if (p < 0.4f) "جارٍ نسخ الملف…" else "جارٍ فك الحزمة والتحقق منها…")
                }
                _state.value = State.Running(0.95f, "جارٍ تثبيت الكتاب…")
                _state.value = State.Done(books.commit(staged))
            } catch (e: ImportException) {
                _state.value = State.Failed(e.message ?: "تعذّر الاستيراد.", e.issues.take(8).map { "${it.where}: ${it.message}" })
            } catch (e: Exception) {
                _state.value = State.Failed("تعذّر الاستيراد: ${e.message ?: e.javaClass.simpleName}", emptyList())
            }
        }
    }

    fun dismiss() { if (_state.value !is State.Running) _state.value = State.Idle }
}
