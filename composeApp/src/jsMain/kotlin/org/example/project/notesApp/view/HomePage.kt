package org.example.project.notesApp.view

import androidx.compose.runtime.*
import org.example.project.notesApp.appstyles.HomeStylesheet
import org.example.project.notesApp.appstyles.Homestylesheet
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.css.Style
import org.jetbrains.compose.web.dom.*

@Composable
fun HomePage(
    notes: List<String>,
    onAddNote: (String) -> Unit,
    onNavigateNotes: () -> Unit,
    onNavigateCreateNote: () -> Unit
) {
    var showPopup by remember { mutableStateOf(false) }
    var newNoteText by remember { mutableStateOf("") }

    // Apply centralized stylesheet
    Style(Homestylesheet)

    Div({ classes(Homestylesheet.container) }) {
        H1({ classes(Homestylesheet.title) }) { Text("Welcome to Notes App") }
        P({ classes(Homestylesheet.subtitle) }) { Text("Manage your notes efficiently with a modern interface.") }

        Div({ classes(Homestylesheet.notesGrid) }) {
            notes.forEach { note ->
                Div({ classes(Homestylesheet.noteCard) }) { Text(note) }
            }
        }

        // Floating Action Button
        Button({ classes(Homestylesheet.fab); onClick { showPopup = true } }) { Text("+") }

        // Popup Modal
        if (showPopup) {
            Div({ classes(Homestylesheet.popup); onClick { showPopup = false } }) {
                Div({
                    classes(Homestylesheet.popupContent)
                    onClick { it.stopPropagation() } // prevent closing when clicking inside
                }) {
                    H3 { Text("Add New Note") }
                    Input(type = org.jetbrains.compose.web.attributes.InputType.Text) {
                        classes(Homestylesheet.popupInput)
                        value(newNoteText)
                        onInput { newNoteText = it.value }
                        placeholder("Enter note text")
                    }
                    Button({
                        classes(Homestylesheet.popupButton)
                        onClick {
                            if (newNoteText.isNotBlank()) {
                                onAddNote(newNoteText)
                                newNoteText = ""
                                showPopup = false
                            }
                        }
                    }) { Text("Save Note") }
                }
            }
        }


    }
}
