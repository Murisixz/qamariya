// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya

import android.app.Application
import android.content.Context
import io.github.qamariya.data.BookFiles
import io.github.qamariya.data.BookImporter
import io.github.qamariya.data.BookRepository
import io.github.qamariya.data.ProgressRepository
import io.github.qamariya.data.QuizRepository
import io.github.qamariya.data.SettingsRepository
import io.github.qamariya.data.ImportController
import io.github.qamariya.data.db.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

/** Hand-written dependency container: small, explicit and easy to follow. */
class AppContainer(context: Context) {
    val db = AppDatabase.create(context)
    val files = BookFiles(context)
    val importer = BookImporter(context, files)
    val books = BookRepository(db, files)
    val progress = ProgressRepository(db)
    val quiz = QuizRepository(db)
    val settings = SettingsRepository(context)
    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    val imports = ImportController(appScope, importer, books)
}

class QamariyaApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        container.files.cleanupStaging()
    }
}
