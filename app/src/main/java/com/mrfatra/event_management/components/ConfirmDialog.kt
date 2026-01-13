package com.mrfatra.event_management.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.TextTitle
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.border
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.surface

@Composable
fun ConfirmDialog(
    title: String,
    message: String,
    show: Boolean,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    confirmText: String = "Ya",
    dismissText: String? = null,
    confirmButtonColor: Color = primary,
    overlayDismiss: Boolean = true,
    backPressDismiss: Boolean = true,
    loading: Boolean = false,
) {
    if (!show) return

    AlertDialog(
        shape = RoundedCornerShape(Dimens.S20),
        containerColor = surface,
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnClickOutside = overlayDismiss,
            dismissOnBackPress = backPressDismiss
        ),
        title = {
            TextTitle(title)
        },
        text = {
            Column {
                Spacer(Modifier.height(Dimens.S10))

                HorizontalDivider(
                    thickness = Dimens.S1,
                    color = border
                )

                Spacer(Modifier.height(Dimens.S20))

                BaseText(
                    text = message,
                    fontSize = 12.sp
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                enabled = !loading,
                shape = RoundedCornerShape(Dimens.S10),
                colors = ButtonDefaults.buttonColors(
                    containerColor = confirmButtonColor,
                    disabledContainerColor = confirmButtonColor.copy(alpha = .5F)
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
                        text = confirmText,
                        color = surface,
                        fontSize = 12.sp
                    )
                }
            }
        },
        dismissButton = {
            dismissText?.let {
                Button(
                    onClick = onDismiss,
                    enabled = !loading,
                    shape = RoundedCornerShape(Dimens.S10),
                    border = BorderStroke(Dimens.S1, border),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = surface
                    )
                ) {
                    BaseText(
                        text = it,
                        fontSize = 12.sp
                    )
                }
            }
        }
    )
}
