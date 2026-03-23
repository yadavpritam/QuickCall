package com.example.quickcall.service


import android.telecom.VideoProfile

object CallController {

    fun answerCall() {
        CallManager.currentCall?.answer(VideoProfile.STATE_AUDIO_ONLY)
    }

    fun endCall() {
        CallManager.currentCall?.disconnect()
    }

    fun muteCall() {
        CallManager.inCallService?.setMuted(true)
    }

    fun unMuteCall() {
        CallManager.inCallService?.setMuted(false)
    }
}