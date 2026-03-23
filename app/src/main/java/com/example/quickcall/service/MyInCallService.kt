package com.example.quickcall.service


import android.content.Intent
import android.telecom.Call
import android.telecom.InCallService

class MyInCallService : InCallService() {

    override fun onCallAdded(call: Call) {
        super.onCallAdded(call)

        CallManager.currentCall = call
        CallManager.inCallService = this
        CallManager.callState.value = call

        val intent = packageManager.getLaunchIntentForPackage(packageName)
        intent?.apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(this)
        }
    }

    override fun onCallRemoved(call: Call) {
        super.onCallRemoved(call)

        CallManager.currentCall = null
        CallManager.inCallService = null
        CallManager.callState.value = null
    }
}