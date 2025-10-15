package org.example.project.notesApp.model.response


import kotlinx.serialization.Serializable

@Serializable
data class Note(
    val id: Int,
    val title: String,
    val content: String,
    val created_at: String
)

@Serializable
data class NoteRequest(
    val title: String,
    val content: String
)
