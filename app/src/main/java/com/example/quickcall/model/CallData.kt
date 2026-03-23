package com.example.quickcall.model

data class CallData(
    val phoneNumber: String = "",
    val callerName: String = "",
    val callState: CallState = CallState.IDLE,
    val isMuted: Boolean = false,
    val isSpeakerOn: Boolean = false,
    val callStartTime: Long = 0L
)