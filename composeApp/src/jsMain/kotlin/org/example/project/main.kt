package org.example.project

import org.example.project.notesApp.view.NotesApp
import org.jetbrains.compose.web.renderComposable
import androidx.compose.runtime.*
import org.example.project.notesApp.controller.LoginController

fun main() {
    val baseUrl = "https://ownnoteapp-hedxcahwcrhwb8hb.canadacentral-01.azurewebsites.net"
    val loginController = LoginController(baseUrl)

    renderComposable(rootElementId = "root") {
        // NotesApp handles login, dashboard, notes, etc.
        NotesApp(baseUrl = baseUrl)
    }
}
