package org.example.project.notesApp.view

import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import org.example.project.notesApp.controller.LoginController
import org.example.project.notesApp.controller.NoteController
import org.example.project.notesApp.helper.TokenStorage
import org.example.project.notesApp.model.response.LoginResponse
import org.example.project.notesApp.model.response.Note

@Composable
fun NotesApp(baseUrl: String) {
    var token by remember { mutableStateOf(TokenStorage.getToken()) }
    var isAuthenticated by remember { mutableStateOf(token != null) }
    var notes by remember { mutableStateOf(mutableListOf<Note>()) }
    var selectedNote by remember { mutableStateOf<Note?>(null) }

    val scope = rememberCoroutineScope()

    // Controllers
    val loginController = remember { LoginController(baseUrl) }
    val noteController = remember(token) {
        token?.let { NoteController(baseUrl) }
    }

    var currentPage by remember { mutableStateOf(if (isAuthenticated) "home" else "login") }

    // Fetch notes from API
    fun fetchNotes() {
        scope.launch {
            noteController?.let { controller ->
                val fetchedNotes = controller.getAllNotes()
                notes.clear()
                notes.addAll(fetchedNotes)
            }
        }
    }

    // Add a new note
    fun addNote(title: String, content: String) {
        scope.launch {
            noteController?.createNote(title, content)
            fetchNotes() // refresh notes after adding
        }
    }

    // Dummy placeholders for total users / crashes
    val totalUsers = 10
    val totalCrashes = 2

    when (currentPage) {
        "login" -> NotesLoginPage(baseUrl) { loginResponse: LoginResponse ->
            TokenStorage.saveToken(loginResponse.access_token)
            token = loginResponse.access_token
            isAuthenticated = true
            currentPage = "home"
            fetchNotes()
        }

        "home" -> DashboardHomePage(
            loginController = loginController,
            totalUsers = totalUsers,
            totalCrashes = totalCrashes,
            onNavigate = { route -> currentPage = route },
            baseUrl = baseUrl
        )

        "notes" -> NotesPage(
            notes = notes,  // full Note objects
            onNavigateDetail = { note ->
                selectedNote = note
                currentPage = "noteDetail"
            },
            onBack = { currentPage = "home" }
        )

        "noteDetail" -> selectedNote?.let { note ->
            NoteDetailPage(
                note = note,
                onBack = { currentPage = "notes" }
            )
        }
    }
}
