package org.example.project.notesApp.view

import org.example.project.notesApp.appstyles.NotesStylesheet


import androidx.compose.runtime.Composable
import org.example.project.notesApp.model.response.Note
import org.jetbrains.compose.web.css.Style
import org.jetbrains.compose.web.dom.*

@Composable
fun NoteDetailPage(note: Note, onBack: () -> Unit) {
    Style(NotesStylesheet)

    Div({ classes(NotesStylesheet.noteDetailContainer) }) {
        Div({ classes(NotesStylesheet.noteDetailCard) }) {
            H2({ classes(NotesStylesheet.noteDetailTitle) }) { Text(note.title) }
            P({ classes(NotesStylesheet.noteDetailContent) }) { Text(note.content) }
            Span({ classes(NotesStylesheet.noteDetailDate) }) { Text("Created: ${note.created_at}") }

            Button({
                classes(NotesStylesheet.backButton)
                onClick { onBack() }
            }) { Text("Back") }
        }
    }
}
