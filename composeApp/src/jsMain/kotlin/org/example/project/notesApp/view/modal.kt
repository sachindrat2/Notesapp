package org.example.project.notesApp.view

import androidx.compose.runtime.*
import org.example.project.notesApp.appstyles.DashboardStylesheet
import org.jetbrains.compose.web.attributes.*
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*

@Composable
fun CreateNoteModal(
    initialTitle: String = "",
    initialContent: String = "",
    onCancel: () -> Unit,
    onSave: (title: String, content: String) -> Unit
) {
    var title by remember { mutableStateOf(initialTitle) }
    var content by remember { mutableStateOf(initialContent) }

    // Overlay background
    Div({
        classes(DashboardStylesheet.modalOverlay)
        onClick { onCancel() } // Clicking outside closes modal
    }) {
        // Modal box
        Div({
            classes(DashboardStylesheet.modal)
            onClick { it.stopPropagation() } // Prevent modal clicks from closing
        }) {
            H3 { Text("Create Note") }

            // Input for title
            Input(
                type = InputType.Text,
                attrs = {
                    placeholder("Note Title")
                    value(title)
                    onInput { title = it.value }
                    style {
                        width(100.percent)
                        marginTop(10.px)
                        padding(8.px)
                        fontSize(16.px)
                    }
                    classes(DashboardStylesheet.modalInput)
                }
            )

            // Text area for note content
            TextArea(
                value = content,
                attrs = {
                    placeholder("Write your note here...")
                    attr("rows", "6")
                    onInput { event -> content = event.value }
                    style {
                        width(100.percent)
                        marginTop(10.px)
                        padding(8.px)
                        fontSize(14.px)
                    }
                    classes(DashboardStylesheet.modalInput)
                }
            )

            // Action buttons
            Div({ classes(DashboardStylesheet.modalActions) }) {
                Button({
                    classes(DashboardStylesheet.cancelButton)
                    onClick { onCancel() }
                }) { Text("Cancel") }

                Button({
                    classes(DashboardStylesheet.saveButton)
                    onClick { onSave(title, content) }
                }) { Text("Save") }
            }
        }
    }
}
