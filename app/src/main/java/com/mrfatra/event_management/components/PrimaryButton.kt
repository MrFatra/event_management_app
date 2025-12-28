package com.mrfatra.event_management.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.ui.theme.buttonText
import com.mrfatra.event_management.ui.theme.instrumentSansBase
import com.mrfatra.event_management.ui.theme.warning500

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .padding(vertical = Dimens.S3),
        shape = RoundedCornerShape(999.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = warning500,
            contentColor = buttonText,
        )
    ) {
        Text(
            text = text,
            style = instrumentSansBase.copy(
                fontWeight = FontWeight.SemiBold
            ),
        )
    }
}
