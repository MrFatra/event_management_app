package com.mrfatra.event_management.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavController
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.error100
import com.mrfatra.event_management.ui.themes.error500
import com.mrfatra.event_management.ui.themes.error900
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.secondary
import com.mrfatra.event_management.utils.getCurrentDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HeaderUser(
    name: String,
    logoutAction: () -> Unit = {},
    loading: Boolean = false,
    isLoggedIn: Boolean = false,
    navController: NavController,
) {
    var shouldShowDialog by remember { mutableStateOf(false) }

    if (shouldShowDialog) {
        ConfirmDialog(
            "Logout",
            "Apakah Anda yakin ingin logout?",
            shouldShowDialog,
            dismissText = "Tidak",
            confirmButtonColor = error500,
            onConfirm = logoutAction,
            onDismiss = { shouldShowDialog = false },
            loading = loading,
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(Dimens.S15),
            verticalAlignment = Alignment.CenterVertically
        ) {
            InitialAvatar(name = name)
            Column(verticalArrangement = Arrangement.spacedBy(Dimens.S5)) {
                TextHead(text = "Hello, $name")
                BaseTextSecondary(getCurrentDate())
            }
        }
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(Dimens.S10))
                .clickable {
                    if (isLoggedIn) {
                        shouldShowDialog = true
                    } else {
                        navController.navigate(Route.LOGIN)
                    }
                }
                .background(if (isLoggedIn) error100 else secondary)
                .padding(Dimens.S10),
        ) {
            Icon(
                painter = painterResource(id = if (isLoggedIn) R.drawable.ic_logout else R.drawable.ic_login),
                contentDescription = if (isLoggedIn) "Logout" else "Login",
                tint = if (isLoggedIn) error900 else primary,
                modifier = Modifier.size(Dimens.iconRegularSize)
            )
        }
    }
}