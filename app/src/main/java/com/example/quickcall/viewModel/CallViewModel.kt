package com.example.quickcall.viewModel

import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.ContactsContract
import android.telecom.Call
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quickcall.model.CallData
import com.example.quickcall.model.CallState
import com.example.quickcall.service.CallManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CallViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(CallData())
    val state: StateFlow<CallData> = _state

    fun startCall(context: Context, number: String) {

        val name = getContactName(context, number)

        _state.value = CallData(
            phoneNumber = number,
            callerName = name,
            callState = CallState.CALLING
        )
    }

    fun onCallConnected() {
        _state.value = _state.value.copy(
            callState = CallState.ACTIVE,
            callStartTime = System.currentTimeMillis()
        )
    }

    fun onIncomingCall(number: String) {
        _state.value = CallData(
            phoneNumber = number,
            callerName = number,
            callState = CallState.RINGING
        )
    }

    fun onCallEnded() {
        _state.value = CallData()
    }


    fun toggleMute() {
        _state.value = _state.value.copy(
            isMuted = !_state.value.isMuted
        )
    }

    fun toggleSpeaker() {
        _state.value = _state.value.copy(
            isSpeakerOn = !_state.value.isSpeakerOn
        )
    }

    init {
        observeRealCall()
    }

    private fun observeRealCall() {
        viewModelScope.launch {
            CallManager.callState.collect { call ->

                if (call == null) {
                    onCallEnded()
                } else {

                    when (call.state) {

                        Call.STATE_RINGING -> {
                            _state.value = _state.value.copy(
                                callState = CallState.RINGING
                            )
                        }

                        Call.STATE_ACTIVE -> {
                            onCallConnected()
                        }
                    }
                }
            }
        }
    }

    private fun getContactName(context: Context, phoneNumber: String): String {

        val permission = ContextCompat.checkSelfPermission(
            context,
            android.Manifest.permission.READ_CONTACTS
        )

        if (permission != PackageManager.PERMISSION_GRANTED) {
            return phoneNumber
        }

        val uri = Uri.withAppendedPath(
            ContactsContract.PhoneLookup.CONTENT_FILTER_URI,
            Uri.encode(phoneNumber)
        )

        val projection = arrayOf(ContactsContract.PhoneLookup.DISPLAY_NAME)

        context.contentResolver.query(uri, projection, null, null, null)?.use { cursor ->
            if (cursor.moveToFirst()) {
                val index = cursor.getColumnIndex(ContactsContract.PhoneLookup.DISPLAY_NAME)
                return cursor.getString(index)
            }
        }

        return phoneNumber
    }
}