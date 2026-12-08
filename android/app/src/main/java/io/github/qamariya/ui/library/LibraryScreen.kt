// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.library

import androidx.lifecycle.compose.dropUnlessResumed
import io.github.qamariya.ui.common.StatusBarIcons
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.WindowInsets
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import io.github.qamariya.data.ImportController
import io.github.qamariya.data.db.BookEntity
import io.github.qamariya.data.db.LessonProgressEntity
import io.github.qamariya.ui.AboutRoute
import io.github.qamariya.ui.BookRoute
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.SettingsRoute
import io.github.qamariya.ui.common.PrimaryButton
import io.github.qamariya.ui.common.QCard
import io.github.qamariya.ui.common.SectionHeader
import io.github.qamariya.ui.common.toColor
import io.github.qamariya.ui.content.PackageImage
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.ui.content.count
import io.github.qamariya.ui.content.countOf
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.theme.ArchShape
import io.github.qamariya.ui.theme.Frieze
import io.github.qamariya.ui.theme.GlassProgress
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import io.github.qamariya.ui.theme.QamariyaWindow
import io.github.qamariya.ui.theme.drawLattice
import java.io.File

@Composable
fun LibraryScreen(nav: NavHostController) {
    val c = LocalContainer.current
    val books by c.books.books.collectAsStateWithLifecycle(initialValue = null)
    val progress by c.progress.observeAll().collectAsStateWithLifecycle(initialValue = emptyList())
    val importState by c.imports.state.collectAsStateWithLifecycle()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri -> if (uri != null) c.imports.start(uri) }
    val pick = { picker.launch(arrayOf("*/*")) }

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(150.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 120.dp),
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) { Hero(onSettings = dropUnlessResumed { nav.navigate(SettingsRoute) }) }
            val list = books
            if (list == null) {
                item(span = { GridItemSpan(maxLineSpan) }) { Box(Modifier.background(MaterialTheme.colorScheme.background).height(400.dp)) }
            } else if (list.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }) { EmptyLibrary(onImport = pick, onHelp = dropUnlessResumed { nav.navigate(AboutRoute) }) }
            } else {
                val recent = list.firstOrNull { it.lastLessonId != null }
                if (recent != null) item(span = { GridItemSpan(maxLineSpan) }) {
                    Box(Modifier.background(MaterialTheme.colorScheme.background).padding(horizontal = 16.dp, vertical = 4.dp)) {
                        ContinueCard(recent, progress) { nav.navigate(LessonRoute(recent.id, recent.lastLessonId!!)) }
                    }
                }
                item(span = { GridItemSpan(maxLineSpan) }) {
                    Box(Modifier.background(MaterialTheme.colorScheme.background).padding(start = 16.dp, end = 16.dp, top = 12.dp)) {
                        SectionHeader("كتبي", trailing = { Text(count(list.size, Ar.BOOK), style = MaterialTheme.typography.labelMedium, color = Q.colors.muted) })
                    }
                }
                // Several grades: one section per grade (the grade with the most recently opened book first),
                // its books in order of subject and part. A single grade keeps the plain most-recent order.
                val groups = list.groupBy { it.gradeLevel to it.gradeName.orEmpty() }
                val sections = if (groups.size <= 1) listOf(null to list)
                    else groups.map { (k, v) -> k.second.ifEmpty { "كتب أخرى" } to v.sortedWith(compareBy({ it.title }, { it.subtitle.orEmpty() })) }
                for ((grade, sectionBooks) in sections) {
                    if (grade != null) item(span = { GridItemSpan(maxLineSpan) }, key = "grade:$grade") {
                        Row(
                            Modifier.background(MaterialTheme.colorScheme.background).padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(grade, style = MaterialTheme.typography.titleSmall, color = Q.colors.saffron)
                            Spacer(Modifier.width(10.dp))
                            Box(Modifier.weight(1f).height(1.dp).background(Q.colors.cardBorder))
                            Spacer(Modifier.width(10.dp))
                            Text(count(sectionBooks.size, Ar.BOOK), style = MaterialTheme.typography.labelSmall, color = Q.colors.muted)
                        }
                    }
                    items(sectionBooks, key = { it.id }) { b ->
                        Box(Modifier.background(MaterialTheme.colorScheme.background).padding(horizontal = 8.dp, vertical = 8.dp)) {
                            BookCard(b, progress.filter { it.bookId == b.id && it.completed }.size) { nav.navigate(BookRoute(b.id)) }
                        }
                    }
                }
            }
            item(span = { GridItemSpan(maxLineSpan) }) { Footer() }
        }
        Box(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars).background(Q.colors.hero))
        if (books?.isNotEmpty() == true) {
            ExtendedFloatingActionButton(
                onClick = pick, containerColor = Palette.Saffron, contentColor = Color(0xFF2A1A00),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier.align(Alignment.BottomEnd).navigationBarsPadding().padding(20.dp),
                icon = { Icon(QIcons.Import, null) }, text = { Text("استيراد كتاب", style = MaterialTheme.typography.labelLarge) },
            )
        }
    }
    ImportDialogs(importState, onDismiss = c.imports::dismiss, onOpen = { id -> c.imports.dismiss(); nav.navigate(BookRoute(id)) })
}

@Composable
private fun Hero(onSettings: () -> Unit) {
    val onHero = Q.colors.onHero
    Box(Modifier.fillMaxWidth().background(Q.colors.hero)) {
        Canvas(Modifier.matchParentSize()) { drawLattice(Color.White.copy(alpha = 0.045f), 44.dp.toPx()) }
StatusBarIcons(dark = false)
        Column(Modifier.statusBarsPadding().padding(start = 20.dp, end = 8.dp, top = 8.dp, bottom = 60.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                QamariyaWindow(Modifier.size(width = 34.dp, height = 46.dp), frame = Palette.Gypsum)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("قمرية", style = MaterialTheme.typography.displaySmall, color = onHero)
                    Text("مكتبتك الدراسية، تعمل دون إنترنت", style = MaterialTheme.typography.bodyMedium, color = onHero.copy(alpha = 0.75f))
                }
                IconButton(onSettings) { Icon(QIcons.Settings, "الإعدادات", tint = onHero) }
            }
        }
        Frieze(Modifier.align(Alignment.BottomCenter).padding(bottom = 40.dp).padding(horizontal = 20.dp), color = Palette.Saffron.copy(alpha = 0.35f), height = 7.dp)
        // the page "sheet" rises over the hero with rounded shoulders
        Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(24.dp).background(MaterialTheme.colorScheme.background, RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)))
    }
}

@Composable
private fun ContinueCard(book: BookEntity, progress: List<LessonProgressEntity>, onClick: () -> Unit) {
    val c = LocalContainer.current
    val lessonTitle by produceState<String?>(null, book.id, book.lastLessonId) {
        value = runCatching { c.books.load(book.id).book.lesson(book.lastLessonId!!)?.title }.getOrNull()
    }
    val accent = book.accentColor?.toColor() ?: MaterialTheme.colorScheme.primary
    val done = progress.count { it.bookId == book.id && it.completed }
    val frac = if (book.lessonCount > 0) done.toFloat() / book.lessonCount else 0f
    QCard(Modifier.fillMaxWidth(), onClick = onClick, color = MaterialTheme.colorScheme.surfaceContainerLowest) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(52.dp).background(accent.copy(alpha = 0.14f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                QamariyaWindow(Modifier.size(width = 24.dp, height = 32.dp), frame = accent, panes = Color.Transparent)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text("تابع من حيث توقفت", style = MaterialTheme.typography.labelMedium, color = Q.colors.saffron)
                Text(lessonTitle ?: "…", style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(book.title, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Icon(QIcons.ChevronEnd, null, tint = Q.colors.muted)
        }
        Spacer(Modifier.height(12.dp))
        GlassProgress(frac, color = accent)
    }
}

@Composable
private fun BookCard(b: BookEntity, completed: Int, onClick: () -> Unit) {
    val c = LocalContainer.current
    val accent = b.accentColor?.toColor() ?: MaterialTheme.colorScheme.primary
    val cover = b.coverPath?.let { c.files.dir(b.id).resolve(it).takeIf(File::isFile) }
    Surface(onClick = onClick, color = Color.Transparent, shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(4.dp)) {
            Box(Modifier.fillMaxWidth().aspectRatio(0.74f).clip(ArchShape(10.dp)).background(accent).padding(5.dp)) {
                Box(Modifier.fillMaxSize().clip(ArchShape(7.dp)).background(Q.colors.hero)) {
                    if (cover != null) PackageImage(cover, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop, fallbackRatio = 0.74f)
                    else Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        QamariyaWindow(Modifier.size(width = 60.dp, height = 80.dp), frame = Palette.Gypsum)
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(b.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            val sub = listOfNotNull(b.subtitle, b.gradeName).firstOrNull()
            if (sub != null) Text(sub, style = MaterialTheme.typography.labelSmall, color = Q.colors.muted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(Modifier.height(8.dp))
            val frac = if (b.lessonCount > 0) completed.toFloat() / b.lessonCount else 0f
            GlassProgress(frac, color = accent, segments = 8, height = 5.dp)
            Spacer(Modifier.height(4.dp))
            Text(
                if (completed == 0) "${count(b.lessonCount, Ar.LESSON)} · ${count(b.questionCount, Ar.QUESTION)}" else "أنجزت ${num(completed)} من ${countOf(b.lessonCount, Ar.LESSON)}",
                style = MaterialTheme.typography.labelSmall, color = Q.colors.muted, maxLines = 1,
            )
        }
    }
}

@Composable
private fun EmptyLibrary(onImport: () -> Unit, onHelp: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.background).padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(width = 150.dp, height = 196.dp).clip(ArchShape()).background(Q.colors.hero).padding(16.dp)) {
            QamariyaWindow(Modifier.fillMaxSize(), frame = Palette.Gypsum)
        }
        Spacer(Modifier.height(24.dp))
        Text("مكتبتك جاهزة لأول كتاب", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(8.dp))
        Text(
            "استورد ملف كتاب بامتداد ‎.qbook‎ من جهازك. يحتوي الملف على الكتاب الأصلي وشروحه ومشاهده ثلاثية الأبعاد وأسئلته، وكل ذلك يعمل دون إنترنت.",
            style = MaterialTheme.typography.bodyMedium, color = Q.colors.muted, textAlign = androidx.compose.ui.text.style.TextAlign.Center,
        )
        Spacer(Modifier.height(24.dp))
        PrimaryButton("استيراد كتاب", onImport, icon = QIcons.Import, color = Palette.Saffron, onColor = Color(0xFF2A1A00))
        TextButton(onHelp) { Text("من أين أحصل على الكتب؟ وكيف أصنعها؟") }
    }
}

@Composable
private fun Footer() {
    androidx.compose.foundation.layout.Column(
        Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.background).padding(start = 24.dp, end = 24.dp, top = 28.dp, bottom = 96.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(QIcons.Shield, null, tint = Q.colors.teal, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(10.dp))
            Text(
                "لا حساب ولا اشتراك ولا إنترنت. كتبك وتقدّمك محفوظة على هذا الجهاز.",
                style = MaterialTheme.typography.bodySmall, color = Q.colors.muted,
            )
        }
        Spacer(Modifier.height(12.dp))
        // The same independence notice as in Settings.
        Text(io.github.qamariya.ui.misc.INDEPENDENCE_NOTICE, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
    }
}

@Composable
private fun ImportDialogs(state: ImportController.State, onDismiss: () -> Unit, onOpen: (String) -> Unit) {
    when (state) {
        ImportController.State.Idle -> Unit
        is ImportController.State.Running -> AlertDialog(
            onDismissRequest = {}, confirmButton = {}, shape = RoundedCornerShape(24.dp),
            title = { Text("استيراد كتاب", style = MaterialTheme.typography.titleLarge) },
            text = {
                Column {
                    Text(state.stage, style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(16.dp))
                    LinearProgressIndicator(progress = { state.progress }, Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)), color = Palette.Saffron)
                }
            },
        )
        is ImportController.State.Done -> AlertDialog(
            onDismissRequest = onDismiss, shape = RoundedCornerShape(24.dp),
            icon = { QamariyaWindow(Modifier.size(width = 36.dp, height = 48.dp), frame = MaterialTheme.colorScheme.primary, panes = Color.Transparent) },
            title = { Text(if (state.result.replacedVersion != null) "تم تحديث الكتاب" else "أُضيف الكتاب إلى مكتبتك", style = MaterialTheme.typography.titleLarge) },
            text = {
                Column {
                    Text(state.result.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    if (state.result.replacedVersion != null) Text("حُفظ تقدّمك السابق في هذا الكتاب.", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                    if (state.result.warnings.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Text("في الحزمة ${count(state.result.warnings.size, Ar.NOTE)} غير مؤثرة، تجدها في صفحة «حول الكتاب».", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                    }
                }
            },
            confirmButton = { TextButton({ onOpen(state.result.bookId) }) { Text("افتح الكتاب", fontWeight = FontWeight.SemiBold) } },
            dismissButton = { TextButton(onDismiss) { Text("لاحقاً") } },
        )
        is ImportController.State.Failed -> AlertDialog(
            onDismissRequest = onDismiss, shape = RoundedCornerShape(24.dp),
            title = { Text("تعذّر الاستيراد", style = MaterialTheme.typography.titleLarge) },
            text = {
                Column {
                    Text(state.message, style = MaterialTheme.typography.bodyMedium)
                    state.details.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted) }
                }
            },
            confirmButton = { TextButton(onDismiss) { Text("حسناً") } },
        )
    }
}
