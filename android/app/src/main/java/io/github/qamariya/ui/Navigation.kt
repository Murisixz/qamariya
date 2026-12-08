// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import io.github.qamariya.AppContainer
import io.github.qamariya.ui.book.BookScreen
import io.github.qamariya.ui.library.LibraryScreen
import io.github.qamariya.ui.lesson.LessonScreen
import io.github.qamariya.ui.misc.AboutScreen
import io.github.qamariya.ui.misc.GlossaryScreen
import io.github.qamariya.ui.misc.ImageViewerScreen
import io.github.qamariya.ui.misc.SettingsScreen
import io.github.qamariya.ui.pages.PagesScreen
import io.github.qamariya.ui.quiz.QuizSessionScreen
import io.github.qamariya.ui.quiz.QuizSetupScreen
import io.github.qamariya.ui.quiz.ResultsScreen
import io.github.qamariya.ui.scene.SceneScreen
import kotlinx.serialization.Serializable

val LocalContainer = staticCompositionLocalOf<AppContainer> { error("no container") }

@Serializable data object LibraryRoute
@Serializable data class BookRoute(val bookId: String, val tab: Int = 0)
@Serializable data class LessonRoute(val bookId: String, val lessonId: String, val block: Int = -1)
@Serializable data class PagesRoute(val bookId: String, val page: Int = -1)
@Serializable data class SceneRoute(val bookId: String, val lessonId: String, val index: Int)
@Serializable data class GlossaryRoute(val bookId: String)
@Serializable data class ImageRoute(val bookId: String, val path: String, val caption: String? = null)
@Serializable data object SettingsRoute
@Serializable data object AboutRoute

/** Pre-selection for the quiz setup screen. */
@Serializable data class QuizSetupRoute(val bookId: String, val units: String = "", val lessons: String = "")

/**
 * A quiz to run. Lists are comma-separated ids. The quiz is rebuilt deterministically from
 * [seed], so the route alone is enough to restore it.
 */
@Serializable data class QuizRoute(
    val bookId: String,
    val title: String,
    val whole: Boolean = false,
    val units: String = "",
    val lessons: String = "",
    val questionIds: String = "",
    val testId: String = "",
    val count: Int = 10,
    val types: String = "",
    val sources: String = "",
    val practice: Boolean = true,
    val timed: Boolean = false,
    val seed: Long = 0,
)

@Serializable data class ResultsRoute(val attemptId: Long, val fresh: Boolean = false)

fun String.ids(): List<String> = split(',').map { it.trim() }.filter { it.isNotEmpty() }

@Composable
fun QamariyaRoot() {
    val nav = rememberNavController()
    // Every screen inherits the page colour and its matching text colour.
    androidx.compose.material3.Surface(color = androidx.compose.material3.MaterialTheme.colorScheme.background) {
    NavHost(
        nav, startDestination = LibraryRoute,
        enterTransition = { fadeIn(tween(220)) + slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Start, tween(260), initialOffset = { it / 8 }) },
        exitTransition = { fadeOut(tween(180)) },
        popEnterTransition = { fadeIn(tween(220)) },
        popExitTransition = { fadeOut(tween(180)) + slideOutOfContainer(AnimatedContentTransitionScope.SlideDirection.End, tween(260), targetOffset = { it / 8 }) },
    ) {
        composable<LibraryRoute> { LibraryScreen(nav) }
        composable<BookRoute> { BookScreen(nav, it.toRoute()) }
        composable<LessonRoute> { LessonScreen(nav, it.toRoute()) }
        composable<PagesRoute> { PagesScreen(nav, it.toRoute()) }
        composable<SceneRoute> { SceneScreen(nav, it.toRoute()) }
        composable<GlossaryRoute> { GlossaryScreen(nav, it.toRoute()) }
        composable<ImageRoute> { ImageViewerScreen(nav, it.toRoute()) }
        composable<SettingsRoute> { SettingsScreen(nav) }
        composable<AboutRoute> { AboutScreen(nav) }
        composable<QuizSetupRoute> { QuizSetupScreen(nav, it.toRoute()) }
        composable<QuizRoute> { QuizSessionScreen(nav, it.toRoute()) }
        composable<ResultsRoute> { ResultsScreen(nav, it.toRoute()) }
    }
    }
}

fun NavHostController.back() { if (previousBackStackEntry != null) popBackStack() }
