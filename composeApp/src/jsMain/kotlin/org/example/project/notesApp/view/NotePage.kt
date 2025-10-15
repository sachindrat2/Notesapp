package org.example.project.notesApp.view

import androidx.compose.runtime.*
import org.example.project.notesApp.model.response.Note
import org.example.project.notesApp.appstyles.NotesStylesheet
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

@Composable
fun NotesPage(
    notes: List<Note>,
    onNavigateDetail: (Note) -> Unit,
    onBack: () -> Unit,

) {
    Style(NotesStylesheet)

    Div({ classes(NotesStylesheet.content) }) {

        Div({
            style {
                display(DisplayStyle.Flex)
                justifyContent(JustifyContent.SpaceBetween)
                alignItems(AlignItems.Center)
                padding(16.px)
            }
        }) {
            Button({
                classes(NotesStylesheet.buttonStyle)
                onClick { onBack() }
            }) { Text("Back") }

        }

        H2({
            style {
                textAlign("center")
                marginTop(16.px)
                marginBottom(24.px)
            }
        }) { Text("Your Notes") }

        Div({ classes(NotesStylesheet.notesContainer) }) {
            notes.forEach { note ->
                Div({
                    classes(NotesStylesheet.noteCard)
                    onClick { onNavigateDetail(note) }
                }) {
                    H3({ classes(NotesStylesheet.noteTitle) }) { Text(note.title) }
                    P({ classes(NotesStylesheet.noteContent) }) { Text(note.content) }
                    Span({ classes(NotesStylesheet.noteDate) }) { Text(note.created_at) }
                }
            }
        }
    }
}
