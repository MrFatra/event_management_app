package com.mrfatra.event_management.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.ui.theme.buttonText
import com.mrfatra.event_management.ui.theme.instrumentSansBase
import com.mrfatra.event_management.ui.theme.surface
import com.mrfatra.event_management.ui.theme.warning500

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String? = null,
    onClick: () -> Unit,
    color: Color = warning500,
    textColor: Color = buttonText,
    isLoading: Boolean = false,
) {
    Button(
        onClick = onClick,
        enabled = !isLoading,
        modifier = modifier.padding(vertical = Dimens.S3),
        shape = RoundedCornerShape(999.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            disabledContainerColor = color.copy(alpha = 0.7f),
            contentColor = textColor,
            disabledContentColor = textColor
        )
    ) {
        Box(
            modifier = Modifier
                .padding(vertical = 6.dp)
                .fillMaxWidth(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    strokeWidth = 2.dp,
                    color = surface
                )
            } else {
                text?.let {
                    Text(
                        text = it,
                        style = instrumentSansBase.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = textColor
                        )
                    )
                }
            }
        }
    }
}