package com.mrfatra.event_management.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.mrfatra.event_management.components.ConfirmDialog
import com.mrfatra.event_management.components.InitialAvatar
import com.mrfatra.event_management.components.PrimaryButton
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.components.core.TextTitle
import com.mrfatra.event_management.presentations.AuthViewModel
import com.mrfatra.event_management.presentations.RegistrationViewModel
import com.mrfatra.event_management.stores.TokenDataStore
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.background
import com.mrfatra.event_management.ui.themes.error100
import com.mrfatra.event_management.ui.themes.error500
import com.mrfatra.event_management.ui.themes.instrumentSans
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.secondary
import com.mrfatra.event_management.ui.themes.success100
import com.mrfatra.event_management.ui.themes.success500
import com.mrfatra.event_management.ui.themes.success900
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.ui.themes.textForeground
import com.mrfatra.event_management.ui.themes.warning100
import com.mrfatra.event_management.ui.themes.warning500
import com.mrfatra.event_management.ui.themes.warning900
import com.mrfatra.event_management.utils.Resource

@Composable
fun ProfileScreen(
    navController: NavController,
    registrationViewModel: RegistrationViewModel = viewModel(factory = RegistrationViewModel.Factory),
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    val context = LocalContext.current
    val tokenDataStore = remember { TokenDataStore(context) }
    val userData by tokenDataStore.userData.collectAsState(initial = null)

    val countState by registrationViewModel.counts.collectAsState()
    val logoutState by authViewModel.logoutState.collectAsState()

    var showLogoutDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        registrationViewModel.countRegistrations()
    }

    if (showLogoutDialog) {
        ConfirmDialog(
            "Logout",
            "Apakah Anda yakin ingin logout?",
            showLogoutDialog,
            dismissText = "Tidak",
            confirmButtonColor = error500,
            onConfirm = { authViewModel.logout() },
            onDismiss = { showLogoutDialog = false },
            loading = logoutState is Resource.Loading,
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(Dimens.S35))

        TextHead("Profil")

        Spacer(modifier = Modifier.height(Dimens.S45))

        // Profile Image Placeholder
        InitialAvatar(userData?.name ?: "Guest", size = 140.dp, fontSize = 42.sp)

        Spacer(modifier = Modifier.height(Dimens.S25))

        TextTitle(text = userData?.name ?: "Guest")

        if (userData?.email != null) {
            BaseTextSecondary(text = userData?.email!!)
        }

        Spacer(modifier = Modifier.height(Dimens.S45))

        // Stats Section
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                .background(Color.White)
                .padding(Dimens.S20)
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(Dimens.S20)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Dimens.S15)
                ) {
                    StatCard(
                        isLoading = countState is Resource.Loading,
                        modifier = Modifier.weight(1f),
                        count = if (countState is Resource.Success) (countState as Resource.Success).data.pending.toString() else "0",
                        label = "Menunggu Pembayaran",
                        containerColor = warning100,
                        contentColor = warning900,
                        borderColor = warning500
                    )

                    StatCard(
                        isLoading = countState is Resource.Loading,
                        modifier = Modifier.weight(1f),
                        count = if (countState is Resource.Success) (countState as Resource.Success).data.registered.toString() else "0",
                        label = "Acara Terdaftar",
                        containerColor = secondary,
                        contentColor = primary,
                        borderColor = primary
                    )

                    StatCard(
                        isLoading = countState is Resource.Loading,
                        modifier = Modifier.weight(1f),
                        count = if (countState is Resource.Success) (countState as Resource.Success).data.attended.toString() else "0",
                        label = "Telah Diikuti",
                        containerColor = success100,
                        contentColor = success900,
                        borderColor = success500
                    )
                }

                PrimaryButton(
                    text = "Keluar",
                    color = error500,
                    textColor = surface,
                    onClick = {
                        showLogoutDialog = true
                    },
                )
            }
        }
    }
}

@Composable
fun StatCard(
    modifier: Modifier = Modifier,
    count: String,
    label: String,
    containerColor: Color,
    contentColor: Color,
    borderColor: Color,
    isLoading: Boolean = false,
) {
    Column(
        modifier = modifier
            .height(110.dp)
            .background(containerColor, RoundedCornerShape(20.dp))
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .padding(Dimens.S10),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = surface
            )
        } else {
            Text(
                text = count, style = androidx.compose.ui.text.TextStyle(
                    fontFamily = instrumentSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = contentColor
                )
            )
            Spacer(modifier = Modifier.height(Dimens.S5))
            Text(
                text = label, style = androidx.compose.ui.text.TextStyle(
                    fontFamily = instrumentSans,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = contentColor
                ), textAlign = TextAlign.Center, lineHeight = 16.sp
            )
        }
    }
}
