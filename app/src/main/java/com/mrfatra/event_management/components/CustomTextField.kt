package com.mrfatra.event_management.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextSmall
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.background
import com.mrfatra.event_management.ui.themes.border
import com.mrfatra.event_management.ui.themes.error500
import com.mrfatra.event_management.ui.themes.instrumentSansBase
import com.mrfatra.event_management.ui.themes.text
import com.mrfatra.event_management.ui.themes.textForeground

@Composable
fun CustomTextField(
    icon: Int,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    hintText: String = "",
    isPassword: Boolean = false,
    errorMessage: String? = null,
    onValueChange: (String) -> Unit = {}
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(Dimens.S5)) {

        Card(
            modifier = modifier.fillMaxWidth(),
            shape = RoundedCornerShape(Dimens.S15),
            border = BorderStroke(1.dp, if (errorMessage != null) error500 else border),
            colors = CardDefaults.cardColors(
                containerColor = background
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.S15),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // ICON
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = if (errorMessage != null) error500 else textForeground,
                    modifier = Modifier.size(Dimens.iconRegularSize)
                )

                Spacer(modifier = Modifier.width(Dimens.S15))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(Dimens.S10)
                ) {

                    // LABEL
                    BaseText(label, color = if (errorMessage != null) error500 else textForeground)

                    // TEXT FIELD
                    BasicTextField(
                        value = value,
                        onValueChange = onValueChange,
                        singleLine = true,
                        visualTransformation =
                            if (isPassword && !passwordVisible)
                                PasswordVisualTransformation()
                            else
                                VisualTransformation.None,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = if (isPassword)
                                KeyboardType.Password
                            else
                                KeyboardType.Text
                        ),
                        textStyle = instrumentSansBase.copy(
                            color = text,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        modifier = Modifier.fillMaxWidth(),
                        decorationBox = { innerTextField ->
                            if (value.isEmpty()) {
                                BaseTextSecondary(
                                    text = hintText,
                                    fontSize = 12.sp,
                                )
                            }
                            innerTextField()
                        }
                    )
                }

                // PASSWORD TOGGLE
                if (isPassword) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        painter = painterResource(
                            if (passwordVisible)
                                R.drawable.ic_eye
                            else
                                R.drawable.ic_eye_slash
                        ),
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable(
                                indication = null,
                                interactionSource = (remember { MutableInteractionSource() })
                            ) {
                                passwordVisible = !passwordVisible
                            }
                    )
                }
            }
        }

        if (errorMessage != null)
            TextSmall(errorMessage, color = error500)
    }
}
