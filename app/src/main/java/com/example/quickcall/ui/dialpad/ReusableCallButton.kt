package com.example.quickcall.ui.dialpad

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ReusableCallButton(
    icon: ImageVector,
    label: String? = null,
    isCircle: Boolean = true,
    size: Dp = 80.dp,
    color1: Color,
    color2: Color = color1,
    iconTint: Color = Color.White,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(size)
                .clip(if (isCircle) CircleShape else RoundedCornerShape(20.dp))
                .background(
                    Brush.linearGradient(listOf(color1, color2))
                )
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(size / 2)
            )
        }

        if (label != null) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label.uppercase(),
                fontSize = 10.sp,
                color = Color.Gray
            )
        }
    }
}