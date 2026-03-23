package com.example.quickcall.ui.active

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickcall.ui.components.CallTimer
import com.example.quickcall.ui.dialpad.ReusableCallButton

@Composable
fun ActiveCallScreen(
    name: String,
    number: String,
    callStartTime: Long,
    isMuted: Boolean,
    isSpeakerOn: Boolean,
    onMuteToggle: () -> Unit,
    onSpeakerToggle: () -> Unit,
    onEndCall: () -> Unit
) {

    val time = CallTimer(callStartTime)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "CALL ACTIVE",
                fontSize = 12.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = name.ifEmpty { "Unknown" },
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {

                Text(
                    text = number,
                    color = Color.Gray,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.width(10.dp))

                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(Color.Green, shape = CircleShape)
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = time,
                    color = Color(0xFF4CAF50),
                    fontSize = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(50.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(30.dp)) {

                ReusableCallButton(
                    icon = Icons.Default.VolumeOff,
                    label = "Mute",
                    isCircle = false,
                    size = 70.dp,
                    color1 = if (isMuted) Color.Red else Color(0xFF1A1A1A)
                ) {
                    onMuteToggle()
                }

                ReusableCallButton(
                    icon = Icons.Default.Dialpad,
                    label = "Keypad",
                    isCircle = false,
                    size = 70.dp,
                    color1 = Color(0xFF1A1A1A)
                ) {}

                ReusableCallButton(
                    icon = Icons.Default.VolumeUp,
                    label = "Speaker",
                    isCircle = false,
                    size = 70.dp,
                    color1 = if (isSpeakerOn) Color(0xFF1B5E20) else Color(0xFF1A1A1A),
                    iconTint = if (isSpeakerOn) Color.Green else Color.Gray
                ) {
                    onSpeakerToggle()
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 50.dp)
        ) {
            ReusableCallButton(
                icon = Icons.Default.CallEnd,
                color1 = Color(0xFFFF5F5F),
                color2 = Color(0xFFB00020),
                size = 90.dp
            ) {
                onEndCall()
            }
        }
    }
}