package org.example.project.notesApp.view

import kotlinx.browser.window
import androidx.compose.runtime.*
import org.example.project.notesApp.appstyles.DashboardStylesheet
import org.jetbrains.compose.web.dom.Div
import org.jetbrains.compose.web.dom.Span
import org.jetbrains.compose.web.dom.Text

@Composable
fun Topbar(selectedMenu: String, sidebarOpen: Boolean, onToggleSidebar: () -> Unit) {
    var windowWidth by remember { mutableStateOf(window.innerWidth) }

    // Update width when window resizes
    LaunchedEffect(Unit) {
        window.addEventListener("resize", {
            windowWidth = window.innerWidth
        })
    }

    // Only show topbar on mobile (e.g., width <= 900px)
    if (windowWidth <= 900) {
        Div({
            classes(DashboardStylesheet.topbar)
            onClick { onToggleSidebar() }
        }) {
            Span { Text(selectedMenu.replaceFirstChar { it.uppercase() }) }
            Span { Text(if (sidebarOpen) "✖" else "☰") } // hamburger / close
        }
    }
}
