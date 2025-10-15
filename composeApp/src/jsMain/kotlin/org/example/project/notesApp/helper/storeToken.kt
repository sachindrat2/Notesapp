package org.example.project.notesApp.helper

import kotlinx.browser.window


object TokenStorage {
    private const val TOKEN_KEY = "ACCESS_TOKEN"

    fun saveToken(token: String) {
        window.localStorage.setItem(TOKEN_KEY, token)
    }

    fun getToken(): String? {
        return window.localStorage.getItem(TOKEN_KEY)
    }

    fun clearToken() {
        window.localStorage.removeItem(TOKEN_KEY)
    }
}
