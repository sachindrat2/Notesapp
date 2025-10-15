package org.example.project.notesApp.view

import androidx.compose.runtime.*
import kotlinx.browser.localStorage
import kotlinx.coroutines.launch
import org.example.project.notesApp.appstyles.DashboardStylesheet
import org.example.project.notesApp.controller.LoginController
import org.example.project.notesApp.controller.NoteController
import org.example.project.notesApp.model.response.Note
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

@Composable
fun DashboardHomePage(
    loginController: LoginController,
    baseUrl: String,
    totalUsers: Int = 0,
    totalCrashes: Int = 0,
    onNavigate: (route: String) -> Unit
) {
    var selectedMenu by remember { mutableStateOf("dashboard") }
    var showCreateModal by remember { mutableStateOf(false) }
    var notes by remember { mutableStateOf(listOf<Note>()) }
    var sidebarOpen by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val accessToken = localStorage.getItem("access_token") ?: ""
    val notesController = remember(accessToken) { NoteController(baseUrl) }

    // Load notes when "notes" tab is selected
    LaunchedEffect(selectedMenu, accessToken) {
        if (selectedMenu == "notes" && accessToken.isNotEmpty()) {
            val loadedNotes = notesController.getAllNotes()
            notes = loadedNotes
        }
    }

    fun addNewNote(title: String, content: String) {
        scope.launch {
            val newNote = notesController.createNote(title = title, content = content)
            newNote?.let { notes = notes + it }
        }
    }

    Style(DashboardStylesheet)

    Div({ classes(DashboardStylesheet.dashboardRoot) }) {

        // Sidebar
        Div({
            classes(
                *listOfNotNull(
                    DashboardStylesheet.sidebar,
                    if (sidebarOpen) DashboardStylesheet.sidebarOpen else null
                ).toTypedArray()
            )
        }) {
            // Brand
            Div({ classes(DashboardStylesheet.brand) }) { Text("Notes Admin") }

            // Menu items
            Div({ classes(DashboardStylesheet.menu) }) {
                MenuItem("Dashboard", "dashboard", selectedMenu) { selectedMenu = "dashboard" }
                MenuItem("Notes", "notes", selectedMenu) { selectedMenu = "notes" }
                MenuItem("Create Note", "create", selectedMenu) {
                    selectedMenu = "create"
                    showCreateModal = true
                }
                MenuItem("Users", "users", selectedMenu) { selectedMenu = "users" }
                MenuItem("Crashes", "crashes", selectedMenu) { selectedMenu = "crashes" }
            }

            // Logout button at the bottom
            Div({ classes(DashboardStylesheet.sidebarFooter) }) {
                Button({
                    classes(DashboardStylesheet.logoutButton)
                    onClick {
                        loginController.logout()
                        onNavigate("login")
                    }
                }) { Text("Logout") }
            }
        }

//
        Topbar(selectedMenu = selectedMenu, sidebarOpen = sidebarOpen) {
            sidebarOpen = !sidebarOpen
        }


        // Main content
        Div({ classes(DashboardStylesheet.main) }) {
            when (selectedMenu) {
                "dashboard" -> DashboardPage(totalUsers, totalCrashes, notes.size)
                "notes" -> NotesPage(notes)
                "users" -> UsersPage(totalUsers)
                "crashes" -> CrashesPage(totalCrashes)
                "create" -> CreateNotePage(onSave = { title, content ->
                    if (title.isNotBlank()) addNewNote(title, content)
                    selectedMenu = "notes"
                }, onCancel = { selectedMenu = "dashboard" })
                else -> P { Text("Page not found") }
            }
        }

        // Floating Action Button
        Button({
            classes(DashboardStylesheet.fab)
            onClick { showCreateModal = true }
        }) { Text("+") }

        // Modal for creating note if FAB clicked
        if (showCreateModal && selectedMenu != "create") {
            CreateNoteModal(
                initialTitle = "",
                initialContent = "",
                onCancel = { showCreateModal = false },
                onSave = { title, content ->
                    if (title.isNotBlank()) addNewNote(title, content)
                    showCreateModal = false
                }
            )
        }
    }
}

@Composable
private fun MenuItem(label: String, key: String, selectedMenu: String, onClickAction: () -> Unit) {
    Button({
        classes(
            if (key == selectedMenu) DashboardStylesheet.menuItemActive
            else DashboardStylesheet.menuItem
        )
        onClick { onClickAction() }
    }) { Text(label) }
}

@Composable
private fun DashboardPage(totalUsers: Int, totalCrashes: Int, notesCount: Int) {
    H3 { Text("Overview") }
    Div({ classes(DashboardStylesheet.cards) }) {
        StatCard("Notes", notesCount.toString(), "Total saved notes")
        StatCard("Users", totalUsers.toString(), "Active users")
        StatCard("Crashes", totalCrashes.toString(), "Recent crashes")
    }
}

@Composable
private fun NotesPage(notes: List<Note>) {
    H3({ classes(DashboardStylesheet.sectionTitle) }) { Text("Notes") }
    Div({ classes(DashboardStylesheet.notesGrid) }) {
        notes.forEach { note ->
            Div({ classes(DashboardStylesheet.noteCard) }) {
                H4 { Text(note.title) }
                P { Text(note.content) }
            }
        }
    }
}

@Composable
private fun UsersPage(totalUsers: Int) {
    H3({ classes(DashboardStylesheet.sectionTitle) }) { Text("Users") }
    P { Text("Total active users: $totalUsers") }
}

@Composable
private fun CrashesPage(totalCrashes: Int) {
    H3({ classes(DashboardStylesheet.sectionTitle) }) { Text("Crashes") }
    P { Text("Recent crashes: $totalCrashes") }
}

@Composable
private fun CreateNotePage(onSave: (title: String, content: String) -> Unit, onCancel: () -> Unit) {
    CreateNoteModal(
        initialTitle = "",
        initialContent = "",
        onCancel = onCancel,
        onSave = onSave
    )
}

@Composable
private fun StatCard(title: String, main: String, subtitle: String) {
    Div({ classes(DashboardStylesheet.card) }) {
        P({ classes(DashboardStylesheet.cardTitle) }) { Text(title) }
        H3 { Text(main) }
        P({ classes(DashboardStylesheet.cardSubtitle) }) { Text(subtitle) }
    }
}
