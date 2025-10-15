package org.example.project.notesApp.view

import androidx.compose.runtime.*
import kotlinx.browser.localStorage
import kotlinx.coroutines.launch
import org.example.project.notesApp.appstyles.LoginStylesheet
import org.example.project.notesApp.controller.LoginController
import org.example.project.notesApp.model.response.LoginResponse
import org.jetbrains.compose.web.attributes.ButtonType
import org.jetbrains.compose.web.css.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.attributes.InputType
import org.jetbrains.compose.web.attributes.onSubmit
import org.jetbrains.compose.web.attributes.placeholder
import org.jetbrains.compose.web.attributes.type

@Composable
fun NotesLoginPage(
    baseUrl: String,
    onLoginSuccess: (LoginResponse) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    val loginController = remember { LoginController(baseUrl) }
    val scope = rememberCoroutineScope()

    Style(LoginStylesheet)

    Div({ classes(LoginStylesheet.page) }) {
        Div({ classes(LoginStylesheet.loginCard) }) {


            if (error != null) {
                Div({ classes(LoginStylesheet.errorText) }) { Text(error!!) }
            }

            // ✅ Wrap fields inside a <form>
            Form(attrs = {
                onSubmit {
                    it.preventDefault() // Prevent default HTML submit behavior
                    error = null
                    loading = true
                    scope.launch {
                        loading = true
                        try {
                            val loginResponse = loginController.noteLogin(username, password)
                            if (loginResponse != null) {
                                localStorage.setItem("access_token", loginResponse.access_token)
                                onLoginSuccess(loginResponse)
                            } else {
                                error = "Login failed: Invalid credentials or server error"
                            }
                        } catch (e: Exception) {
                            console.error("Login error:", e)
                            error = "Login failed: ${e.message}"
                        } finally {
                            loading = false
                        }
                    }

                }
            }) {
                Input(type = InputType.Text, attrs = {
                    placeholder("Username")
                    value(username)
                    onInput { username = it.value }
                    classes(LoginStylesheet.loginInput)
                })

                Div({
                    style {
                        position(Position.Relative)
                        width(100.percent)
                        marginBottom(20.px)
                    }
                }) {
                    Input(type = if (showPassword) InputType.Text else InputType.Password, attrs = {
                        placeholder("Password")
                        value(password)
                        onInput { password = it.value }
                        classes(LoginStylesheet.loginInput)
                    })

                    Button(attrs = {
                        classes(LoginStylesheet.toggleButton)
                        onClick { showPassword = !showPassword }
                        type(ButtonType.Button) // ✅ Important so it doesn’t submit
                    }) { Text(if (showPassword) "Hide" else "Show") }
                }

                Button(attrs = {
                    classes(LoginStylesheet.loginButton)
                    type(ButtonType.Submit) // ✅ Correct type
                }) {
                    if (loading) Text("Logging in...") else Text("Login")
                }
            }
        }
    }
}
