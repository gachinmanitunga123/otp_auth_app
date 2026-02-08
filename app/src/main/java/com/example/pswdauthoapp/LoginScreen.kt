package com.example.pswdauthoapp

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pswdauthoapp.dataclass.AuthUiState

@Composable
fun LoginScreen(state: AuthUiState, vm: AuthViewModel) {

    Column(Modifier.padding(24.dp)) {

        OutlinedTextField(
            value = state.email,
            onValueChange = vm::updateEmail,
            label = { Text("Email") }
        )

        if (state.isOtpSent) {


            OutlinedTextField(
                value = state.otpInput,
                onValueChange = vm::updateOtp,
                label = { Text("Enter OTP") }
            )

            Text("OTP expires in: ${state.otpSecondsLeft}s")
        }
        Spacer(Modifier.height(8.dp))

            Button(onClick = { vm.sendOtp() }) {
                Text("Send OTP")
                /*if(state.canResend) {
                    Text("Resend OTP")
                }*/

            }

       /* if (state.canResend) {
            Button(
                onClick = { vm.sendOtp() },
                enabled = state.canResend
            ) {
                Text("Resend OTP")
            }
        }*/


        if (state.isOtpSent) {
            Button(onClick = { vm.verifyOtp() }) {
                Text("Verify OTP")
            }
        }

        state.error?.let {
            Text(it, color = Color.Red)
        }
    }

}


@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    val fakeState = AuthUiState(
        email = "test@gmail.com",
        isOtpSent = true
    )

    LoginScreen(
        state = fakeState,
        vm = AuthViewModel()
    )
}
