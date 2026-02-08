package com.example.pswdauthoapp

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pswdauthoapp.dataclass.AuthUiState
import com.example.pswdauthoapp.dataclass.OtpData
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber


class AuthViewModel : ViewModel() {

    private val otpStore = mutableMapOf<String, OtpData>()
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState = _uiState.asStateFlow()

    private var timerJob: Job? = null

    private var otpTimerJob: Job? = null

    fun updateEmail(value: String) {
        _uiState.update { it.copy(email = value) }
    }

    fun updateOtp(value: String) {
        _uiState.update { it.copy(otpInput = value) }
    }

    fun sendOtp() {
        val email = _uiState.value.email
        if (email.isBlank()){
            _uiState.update { it.copy(error = "Email cannot be empty") }
            return
        }


        val otp = (100000..999999).random().toString()
        val expiry = System.currentTimeMillis() + 60_000

        otpStore[email] = OtpData(otp, expiry, 3)

        Timber.d("OTP generated for $email: $otp")

        Timber.d("OTP generated: $otp")

        startOtpTimer()

        Timber.i("Event: OTP generated")

        println("OTP >>> $otp")
        _uiState.update {
            it.copy(isOtpSent = true, otpInput = "", error = null, canResend = false,
                otpSecondsLeft = 60)
        }
    }

    private fun startOtpTimer() {
        otpTimerJob?.cancel()

        otpTimerJob = viewModelScope.launch {
            for (i in 60 downTo 0) {
                _uiState.update {
                    it.copy(
                        otpSecondsLeft = i,
                        canResend = i == 0
                    )
                }
                delay(1000)
            }
        }
    }

    fun verifyOtp() {
        val email = _uiState.value.email
        val input = _uiState.value.otpInput
        val data = otpStore[email]

        if (data == null || System.currentTimeMillis() > data.expiryTime) {
            Timber.w("OTP expired")
            _uiState.update { it.copy(error = "OTP expired") }
            return
        }

        if (input == data.otp) {
            Timber.i("Event: OTP validation success")
            startSession()
        } else {
            data.attemptsLeft--
            Timber.w("Event: OTP validation failure")

            if (data.attemptsLeft <= 0) {
                otpStore.remove(email)
                _uiState.update { it.copy(error = "Too many attempts") }
            } else {
                _uiState.update { it.copy(error = "Invalid OTP. Attempts left: ${data.attemptsLeft}") }
            }
        }
    }

    private fun startSession() {
        otpTimerJob?.cancel()
        val start = System.currentTimeMillis()
        _uiState.update {
            it.copy(
                isLoggedIn = true,
                sessionStart = start,
                error = null
            )
        }

        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000)
                val elapsed = System.currentTimeMillis() - start
                val mm = (elapsed / 1000) / 60
                val ss = (elapsed / 1000) % 60
                _uiState.update {
                    it.copy(sessionDuration = "%02d:%02d".format(mm, ss))
                }
            }
        }
    }

    fun logout() {
        timerJob?.cancel()
        Timber.i("Event: Logout")

        _uiState.value = AuthUiState()
    }
}
