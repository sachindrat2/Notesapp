package org.example.project.notesApp.controller

import io.ktor.client.*
import io.ktor.client.call.body
import io.ktor.client.engine.js.Js
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.example.project.notesApp.helper.TokenStorage
import org.example.project.notesApp.model.response.Note
import org.example.project.notesApp.model.response.NoteRequest

class NoteController(private val baseUrl: String) {

    private val client = HttpClient(Js) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    private fun HttpRequestBuilder.auth() {
        TokenStorage.getToken()?.let { token ->
            header("Authorization", "Bearer $token")
        }
    }

    // Fetch all notes
    suspend fun getAllNotes(): List<Note> {
        return try {
            val response = client.get("$baseUrl/notes") { auth() }
            if (response.status == HttpStatusCode.OK) {
                response.body()
            } else {
                console.error("Get all notes failed: ${response.status}")
                emptyList()
            }
        } catch (e: Exception) {
            console.error("Get all notes error: ${e.message}")
            emptyList()
        }
    }

    // Create a note with title and content
    suspend fun createNote(title: String, content: String): Note? {
        return try {
            val response = client.post("$baseUrl/notes") {
                contentType(ContentType.Application.Json)
                auth()
                setBody(NoteRequest(title = title, content = content))
            }
            if (response.status == HttpStatusCode.Created) {
                response.body()
            } else {
                console.error("Create note failed: ${response.status}")
                null
            }
        } catch (e: Exception) {
            console.error("Create note error: ${e.message}")
            null
        }
    }

    // Update a note
    suspend fun updateNote(id: String, title: String, content: String): Note? {
        return try {
            val response = client.put("$baseUrl/notes/$id") {
                contentType(ContentType.Application.Json)
                auth()
                setBody(NoteRequest(title, content))
            }
            if (response.status == HttpStatusCode.OK) {
                response.body()
            } else {
                console.error("Update note failed: ${response.status}")
                null
            }
        } catch (e: Exception) {
            console.error("Update note error: ${e.message}")
            null
        }
    }

    // Delete a note
    suspend fun deleteNote(id: String): Boolean {
        return try {
            val response = client.delete("$baseUrl/notes/$id") { auth() }
            response.status == HttpStatusCode.NoContent
        } catch (e: Exception) {
            console.error("Delete note error: ${e.message}")
            false
        }
    }
}
