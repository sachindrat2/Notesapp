package org.example.project.notesApp.controller

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.js.Js
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.forms.submitForm
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.Parameters
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.await
import kotlinx.serialization.json.Json
import org.example.project.notesApp.model.response.LoginRequest
import org.example.project.notesApp.model.response.LoginResponse
class LoginController(private val baseUrl: String) {

    private val client = HttpClient(Js) {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    private var accessToken: String? = null

    suspend fun noteLogin(username: String, password: String): LoginResponse? {
        return try {
            val response = client.submitForm(
                url = "$baseUrl/token",
                formParameters = Parameters.build {
                    append("username", username)
                    append("password", password)
                    append("grant_type", "password")
                }
            )

            val loginResponse = response.body<LoginResponse>()
            accessToken = loginResponse.access_token
            loginResponse

        } catch (e: Exception) {
            console.error("Login error: ${e.message}")
            null
        }
    }

    fun logout() {
        // For client-side logout, just clear the token
        accessToken = null
        console.log("✅ Logged out")
    }

    fun isLoggedIn(): Boolean = accessToken != null
}



