package com.example.quickcall

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.telecom.TelecomManager
import android.telephony.PhoneStateListener
import android.telephony.TelephonyManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import com.example.quickcall.model.CallState
import com.example.quickcall.service.CallController
import com.example.quickcall.ui.active.ActiveCallScreen
import com.example.quickcall.ui.dialpad.DialPadScreen
import com.example.quickcall.ui.incoming.IncomingCallScreen
import com.example.quickcall.ui.outgoing.OutgoingCallScreen
import com.example.quickcall.ui.theme.QuickCallTheme
import com.example.quickcall.viewModel.CallViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val viewModel: CallViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            val intent = Intent(TelecomManager.ACTION_CHANGE_DEFAULT_DIALER)
            intent.putExtra(
                TelecomManager.EXTRA_CHANGE_DEFAULT_DIALER_PACKAGE_NAME,
                packageName
            )
            startActivity(intent)
            val context = LocalContext.current
            val state by viewModel.state.collectAsState()

            val callPermissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) {}

            val contactPermissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) {}
            val phoneStatePermissionLauncher = rememberLauncherForActivityResult(
                ActivityResultContracts.RequestPermission()
            ) { granted ->
                if (granted) {
                    observeCallState(context)
                }
            }

            LaunchedEffect(Unit) {
                callPermissionLauncher.launch(android.Manifest.permission.CALL_PHONE)
                contactPermissionLauncher.launch(android.Manifest.permission.READ_CONTACTS)
                phoneStatePermissionLauncher.launch(android.Manifest.permission.READ_PHONE_STATE)

                observeCallState(context)
            }

            QuickCallTheme {

                when (state.callState) {

                    CallState.IDLE -> DialPadScreen(
                        onCallClick = { number ->

                            viewModel.startCall(context, number)

                            val intent = Intent(Intent.ACTION_CALL).apply {
                                data = Uri.parse("tel:$number")
                            }
                            context.startActivity(intent)
                        }
                    )

                    CallState.CALLING -> OutgoingCallScreen(
                        name = state.callerName,
                        number = state.phoneNumber,
                        isMuted = state.isMuted,
                        isSpeakerOn = state.isSpeakerOn,
                        onMuteToggle = { viewModel.toggleMute() },
                        onSpeakerToggle = { viewModel.toggleSpeaker() },
                        onEndCall = { viewModel.onCallEnded() }
                    )

                    CallState.ACTIVE -> ActiveCallScreen(
                        name = state.callerName,
                        number = state.phoneNumber,
                        callStartTime = state.callStartTime,
                        isMuted = state.isMuted,
                        isSpeakerOn = state.isSpeakerOn,
                        onMuteToggle = {
                            if (state.isMuted) {
                                CallController.unMuteCall()
                            } else {
                                CallController.muteCall()
                            }
                            viewModel.toggleMute()
                        },
                        onSpeakerToggle = {
                            viewModel.toggleSpeaker()
                        },
                        onEndCall = { viewModel.onCallEnded() }
                    )

                    CallState.RINGING -> IncomingCallScreen(
                        name = state.callerName,
                        number = state.phoneNumber,
                        onAccept = {
                            CallController.answerCall()
                        },
                        onDecline = {
                            CallController.endCall()
                        }
                    )
                }
            }
        }
    }

    private fun observeCallState(context: Context) {

        val telephonyManager =
            context.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager

        telephonyManager.listen(object : PhoneStateListener() {

            override fun onCallStateChanged(state: Int, phoneNumber: String?) {

                when (state) {

                    TelephonyManager.CALL_STATE_RINGING -> {
                        viewModel.onIncomingCall(phoneNumber ?: "Unknown")
                    }

                    TelephonyManager.CALL_STATE_OFFHOOK -> {
                        viewModel.onCallConnected()
                    }

                    TelephonyManager.CALL_STATE_IDLE -> {
                        viewModel.onCallEnded()
                    }
                }
            }
        }, PhoneStateListener.LISTEN_CALL_STATE)
    }
}