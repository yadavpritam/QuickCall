package com.example.quickcall.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.delay

@Composable
fun CallTimer(startTime: Long): String {
    val time = remember { mutableStateOf("00:00") }

    LaunchedEffect(startTime) {
        while (true) {
            val seconds = ((System.currentTimeMillis() - startTime) / 1000).toInt()
            val min = seconds / 60
            val sec = seconds % 60

            time.value = String.format("%02d:%02d", min, sec)

            delay(1000)
        }
    }

    return time.value
}