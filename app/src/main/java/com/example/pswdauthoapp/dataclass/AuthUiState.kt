package com.example.pswdauthoapp.dataclass

data class AuthUiState(
    val email: String = "",
    val otpInput: String = "",
    val isOtpSent: Boolean = false,
    val isLoggedIn: Boolean = false,
    val error: String? = null,

    val otpSecondsLeft: Int = 0,
    val canResend: Boolean = false,

    val sessionStart: Long? = null,
    val sessionDuration: String = "00:00"
)
