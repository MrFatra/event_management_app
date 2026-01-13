package com.mrfatra.event_management.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextTitle
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.border
import com.mrfatra.event_management.ui.themes.instrumentSansBase
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.ui.themes.text
import com.mrfatra.event_management.ui.themes.warning500
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp

@Composable
fun RatingDialog(
    show: Boolean,
    onDismiss: () -> Unit,
    onSubmit: (Int, String) -> Unit,
    overlayDismiss: Boolean = true,
    backPressDismiss: Boolean = true,
    loading: Boolean = false,
) {
    if (!show) return

    var rating by remember { mutableStateOf(0) }

    var comment by remember { mutableStateOf("") }

    val focusManager = LocalFocusManager.current

    AlertDialog(
        shape = RoundedCornerShape(Dimens.S20),
        containerColor = surface,
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnClickOutside = overlayDismiss,
            dismissOnBackPress = backPressDismiss
        ),
        title = {
            TextTitle("Seberapa puas Anda dengan event ini?")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(Dimens.S20),
                modifier = Modifier
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onTap = {
                                focusManager.clearFocus()
                            }
                        )
                    }
            ) {
                RatingStars(
                    rating = rating,
                    onRatingChange = { rating = it }
                )

                BaseText(
                    text = when (rating) {
                        1 -> "Sangat buruk"
                        2 -> "Kurang"
                        3 -> "Cukup"
                        4 -> "Bagus"
                        5 -> "Sangat bagus"
                        else -> ""
                    },
                )

                OutlinedTextField(
                    value = comment,
                    onValueChange = { comment = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(Dimens.S100),
                    shape = RoundedCornerShape(Dimens.S10),
                    textStyle = instrumentSansBase.copy(
                        color = text,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    ),
                    placeholder = {
                        BaseTextSecondary(
                            text = "Tulis komentar (opsional)",
                            fontSize = 12.sp,
                        )
                    },
                    maxLines = 4,
                    enabled = rating > 0,

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = primary,
                        unfocusedBorderColor = border,
                        cursorColor = primary
                    )
                )

            }
        },
        confirmButton = {
            Button(
                enabled = rating > 0,
                onClick = {
                    onSubmit(rating, comment)
                    onDismiss()
                },
                shape = RoundedCornerShape(Dimens.S10),
                colors = ButtonDefaults.buttonColors(
                    containerColor = primary,
                    disabledContainerColor = primary.copy(alpha = .5F)
                )
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = primary
                    )
                } else {
                    BaseText(
                        text = "Kirim",
                        color = surface,
                        fontSize = 12.sp
                    )
                }
            }
        },
        dismissButton = {
            Button(
                onClick = onDismiss,
                //TODO Handle load state
                enabled = true,
                shape = RoundedCornerShape(Dimens.S10),
                border = BorderStroke(Dimens.S1, border),
                colors = ButtonDefaults.buttonColors(
                    containerColor = surface
                )
            ) {
                BaseText(
                    text = "Batal",
                    fontSize = 12.sp
                )
            }
        }
    )
}

@Composable
fun RatingStars(
    rating: Int,
    onRatingChange: (Int) -> Unit,
    maxRating: Int = 5
) {
    Row {
        for (i in 1..maxRating) {
            Icon(
                painter = painterResource(if (i <= rating) R.drawable.ic_start_checked else R.drawable.ic_star),
                contentDescription = "Star $i",
                tint = warning500,
                modifier = Modifier
                    .size(Dimens.S30)
                    .clickable(
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    ) { onRatingChange(i) },
            )
        }
    }
}

