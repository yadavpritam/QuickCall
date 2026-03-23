package com.example.quickcall.service

import android.telecom.Call
import android.telecom.InCallService
import kotlinx.coroutines.flow.MutableStateFlow

object CallManager {

    var currentCall: Call? = null
    var inCallService: InCallService? = null

    val callState = MutableStateFlow<Call?>(null)
}
