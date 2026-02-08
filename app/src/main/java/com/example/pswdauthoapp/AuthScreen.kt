package com.example.pswdauthoapp

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun AuthScreen(viewModel: AuthViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsState()

    if (state.isLoggedIn) {
        SessionScreen(state, viewModel)
    } else {
        LoginScreen(state, viewModel)
    }
}
