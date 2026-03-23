package com.example.quickcall.ui.dialpad

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backspace
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quickcall.ui.theme.BackgroundDark
import com.example.quickcall.ui.theme.PrimaryGreen
import com.example.quickcall.ui.theme.PrimaryGreenDark
import com.example.quickcall.ui.theme.TextPrimary
import com.example.quickcall.ui.theme.TextSecondary

@Composable
fun DialPadScreen(
    onCallClick: (String) -> Unit
) {

    var number by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 60.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            NumberDisplay(
                number = number,
                onValueChange = { number = it },
                onDelete = {
                    if (number.isNotEmpty()) {
                        number = number.dropLast(1)
                    }
                }
            )

            DialPad { digit ->
                number += digit
            }

            Spacer(modifier = Modifier.height(20.dp))

            ReusableCallButton(
                icon = Icons.Default.Call,
                color1 = if (number.isNotEmpty()) PrimaryGreen else Color.Gray,
                color2 = if (number.isNotEmpty()) PrimaryGreenDark else Color.Gray,
                iconTint = Color.Black
            ) {
                if (number.isNotEmpty()) {
                    onCallClick(number)
                }
            }
        }
    }
}

@Composable
fun NumberDisplay(
    number: String,
    onDelete: () -> Unit,
    onValueChange: (String) -> Unit,
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 30.dp),
        contentAlignment = Alignment.Center
    ) {

        BasicTextField(
            value = number,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 36.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White,
                textAlign = TextAlign.Center
            ),
            cursorBrush = SolidColor(Color.White),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            decorationBox = { innerTextField ->
                Box(contentAlignment = Alignment.Center) {
                    if (number.isEmpty()) {
                        Text(
                            text = "Enter number",
                            color = TextSecondary,
                            fontSize = 20.sp
                        )
                    }
                    innerTextField()
                }
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Backspace,
                    contentDescription = null,
                    tint = TextSecondary
                )
            }
        }
    }
}
@Composable
fun DialPad(onClick: (String) -> Unit) {
    val buttons = listOf(
        "1" to "",
        "2" to "ABC",
        "3" to "DEF",
        "4" to "GHI",
        "5" to "JKL",
        "6" to "MNO",
        "7" to "PQRS",
        "8" to "TUV",
        "9" to "WXYZ",
        "*" to "",
        "0" to "+",
        "#" to ""
    )
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        buttons.chunked(3).forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.padding(vertical = 10.dp)
            ) {
                row.forEach { (num, text) ->
                    DialButton(num, text) {
                        onClick(num)
                    }

                }

            }
        }

    }


}

@Composable
fun DialButton(number: String, latter: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(80.dp)
            .clip(CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = number, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextPrimary
            )
            if (latter.isNotEmpty()) {
                Text(
                    latter, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = TextSecondary
                )
            }
        }
    }
}

