package com.example.quickcall.ui.outgoing


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickcall.ui.dialpad.ReusableCallButton

@Composable
fun OutgoingCallScreen(
    name: String,
    number: String,
    isMuted: Boolean,
    isSpeakerOn: Boolean,
    onMuteToggle: () -> Unit,
    onSpeakerToggle: () -> Unit,
    onEndCall: () -> Unit
) {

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
                text = name.ifEmpty { "Unknown" },
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "CALLING...",
                fontSize = 14.sp,
                color = Color.Gray,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = number,
                fontSize = 18.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(50.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {

                CallOption(
                    label = "Mute",
                    isActive = isMuted,
                    icon = Icons.Default.VolumeOff
                ) {
                    onMuteToggle()
                }

                CallOption(
                    label = "Keypad",
                    isActive = false,
                    icon = Icons.Default.Dialpad
                ) {}

                CallOption(
                    label = "Speaker",
                    isActive = isSpeakerOn,
                    icon = Icons.Default.VolumeUp
                ) {
                    onSpeakerToggle()
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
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
@Composable
fun CallOption(
    label: String,
    icon: ImageVector,
    isActive: Boolean,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .size(90.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(
                if (isActive) Color(0xFF1B5E20) else Color(0xFF1A1A1A)
            )
            .clickable { onClick() },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            icon,
            contentDescription = null,
            tint = if (isActive) Color.Green else Color.Gray
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = label.uppercase(),
            fontSize = 10.sp,
            color = if (isActive) Color.Green else Color.Gray
        )
    }
}