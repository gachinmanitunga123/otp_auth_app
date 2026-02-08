package com.example.pswdauthoapp

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Date
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.ui.tooling.preview.Preview
import com.example.pswdauthoapp.dataclass.AuthUiState


@Composable
fun SessionScreen(state: AuthUiState, vm: AuthViewModel) {

    Column(Modifier.padding(24.dp))
    {

        Spacer(Modifier.height(50.dp))
        Text("Session Started:")
        Spacer(Modifier.height(16.dp))

        Text(Date(state.sessionStart!!).toString())

        Spacer(Modifier.height(16.dp))

        Text("Duration: ${state.sessionDuration}")

        Spacer(Modifier.height(16.dp))

        Button(onClick = { vm.logout() }) {
            Text("Logout")
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun SessionScreen_Preview() {

    val fakeState = AuthUiState(
        isLoggedIn = true,
        sessionStart = System.currentTimeMillis(),
        sessionDuration = "01:30"
    )

    SessionScreen(
        state = fakeState,
        vm = AuthViewModel()
    )
}



