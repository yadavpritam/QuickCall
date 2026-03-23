package com.example.quickcall.ui.incoming


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickcall.ui.dialpad.ReusableCallButton

@Composable
fun IncomingCallScreen(
    name: String,
    number: String,
    onAccept: () -> Unit,
    onDecline: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 80.dp, horizontal = 24.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                Text(
                    text = "INCOMING CALL",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    letterSpacing = 3.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = name.ifEmpty { "Unknown Caller" },
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = number,
                    fontSize = 18.sp,
                    color = Color(0xFF4CAF50)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                ReusableCallButton(
                    icon = Icons.Default.CallEnd,
                    label = "Decline",
                    color1 = Color(0xFFFF5F5F),
                    color2 = Color(0xFFB00020)
                ) {
                    onDecline()
                }

                ReusableCallButton(
                    icon = Icons.Default.Call,
                    label = "Accept",
                    color1 = Color(0xFF4CAF50),
                    color2 = Color(0xFF2E7D32),
                    iconTint = Color.Black
                ) {
                    onAccept()
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                BottomOption("Message", Icons.Default.Message)
                BottomOption("Remind Me", Icons.Default.Alarm)
            }
        }
    }
}
@Composable
fun BottomOption(text: String, icon: ImageVector) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.clickable { }
    ) {

        Icon(
            icon,
            contentDescription = null,
            tint = Color.Gray
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = text,
            color = Color.Gray
        )
    }
}