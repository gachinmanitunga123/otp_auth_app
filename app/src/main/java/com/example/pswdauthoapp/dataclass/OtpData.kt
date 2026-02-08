package com.example.pswdauthoapp.dataclass

data class OtpData(
    val otp: String,
    val expiryTime: Long,
    var attemptsLeft: Int
)
