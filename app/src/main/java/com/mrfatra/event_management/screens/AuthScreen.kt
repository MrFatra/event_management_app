package com.mrfatra.event_management.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CardElevation
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.ConfirmDialog
import com.mrfatra.event_management.components.CustomTextField
import com.mrfatra.event_management.components.PrimaryButton
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.models.login.LoginRequest
import com.mrfatra.event_management.models.register.RegisterRequest
import com.mrfatra.event_management.presentations.AuthViewModel
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.border
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.utils.Resource
import kotlinx.coroutines.launch

@Composable
fun AuthScreen(
    navController: NavController,
    viewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    val loginState by viewModel.loginState.collectAsState()
    val registerState by viewModel.registerState.collectAsState()

    var page by remember { mutableStateOf(Route.LOGIN) }

    val state = if (page == Route.LOGIN) loginState else registerState

    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var showRegisterSuccessDialog by remember { mutableStateOf(false) }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }

    LaunchedEffect(
        key1 = state is Resource.Success,
        key2 = state is Resource.Error
    ) {
        when (state) {
            is Resource.Success -> {
                if (page == Route.LOGIN) {
                    navController.navigate(Route.HOME) {
                        popUpTo(Route.LOGIN) { inclusive = true }
                    }
                } else {
                    showRegisterSuccessDialog = true
                    email = ""
                    password = ""
                    fullName = ""
                    page = Route.LOGIN
                }

                viewModel.resetAllState()
            }

            is Resource.Error -> {
                val error = state as Resource.Error

                if (!error.errors.isNullOrEmpty()) {
                    emailError = error.errors["email"]?.firstOrNull()
                    passwordError = error.errors["password"]?.firstOrNull()
                } else {
                    scope.launch {
                        snackbarHostState.showSnackbar(
                            message = error.message ?: "Terjadi kesalahan"
                        )
                    }
                }

                viewModel.resetAllState()
            }

            else -> Unit
        }
    }

    if (showRegisterSuccessDialog) {
        ConfirmDialog(
            show = showRegisterSuccessDialog,
            title = "Registrasi Berhasil",
            message = "Akun berhasil dibuat. Silakan login.",
            confirmText = "Tutup",
            overlayDismiss = false,
            backPressDismiss = false,
            onConfirm = {
                showRegisterSuccessDialog = false
            },
            onDismiss = {
                showRegisterSuccessDialog = false
            }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {

        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            Image(
                painter = painterResource(R.drawable.pattern_auth_top),
                contentDescription = null,
                modifier = Modifier.align(Alignment.TopStart)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomEnd)
        ) {
            Row {
                Column(
                    modifier = Modifier
                        .padding(horizontal = Dimens.S20)
                        .align(Alignment.CenterVertically)
                ) {
                    if (page == Route.LOGIN) {
                        TextHead("Masuk")
                        Spacer(modifier = Modifier.height(Dimens.S10))
                        BaseTextSecondary("Silahkan masuk untuk melihat \nupdate event terbaru.")
                    } else {
                        TextHead("Daftar")
                        Spacer(modifier = Modifier.height(Dimens.S10))
                        BaseTextSecondary("Buat akun untuk mulai \nmengikuti berbagai event.")
                    }
                }
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(R.drawable.pattern_auth_bottom),
                        contentDescription = null,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .offset(y = 35.dp)
                    )
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.End), shape = RoundedCornerShape(
                    topStart = Dimens.S35,
                    topEnd = Dimens.S35,
                ), border = BorderStroke(1.dp, border), colors = CardDefaults.cardColors(
                    containerColor = surface
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Dimens.S20, vertical = Dimens.S30),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Card(
                        border = BorderStroke(1.dp, border),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = Dimens.S45),
                        colors = CardDefaults.cardColors(containerColor = surface)
                    ) {
                        Row(
                            modifier = Modifier.padding(4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }) {
                                        page = Route.LOGIN
                                    },
                                shape = RoundedCornerShape(50),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (page == Route.LOGIN) primary else surface
                                )
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(vertical = 10.dp)
                                        .fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    BaseText(
                                        text = "Masuk",
                                        color = if (page == Route.LOGIN) surface else primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }) {
                                        page = Route.REGISTER
                                    },
                                shape = RoundedCornerShape(50),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (page != Route.LOGIN) primary else surface
                                )
                            ) {
                                Box(
                                    modifier = Modifier
                                        .padding(vertical = 10.dp)
                                        .fillMaxWidth(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    BaseText(
                                        text = "Daftar",
                                        color = if (page != Route.LOGIN) surface else primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(Dimens.S45))

                    @OptIn(ExperimentalAnimationApi::class) AnimatedContent(
                        targetState = page, transitionSpec = {
                            if (targetState == Route.REGISTER) {
                                slideInHorizontally(
                                    animationSpec = tween(300),
                                    initialOffsetX = { it }) with slideOutHorizontally(
                                    animationSpec = tween(300), targetOffsetX = { -it })
                            } else {
                                slideInHorizontally(
                                    animationSpec = tween(300),
                                    initialOffsetX = { -it }) with slideOutHorizontally(
                                    animationSpec = tween(300), targetOffsetX = { it })
                            }
                        }, label = "Auth Slide"
                    ) { targetPage ->

                        Column {

                            CustomTextField(
                                icon = R.drawable.ic_email,
                                label = "Alamat Email",
                                hintText = "email@example.com",
                                value = email,
                                errorMessage = emailError,
                                onValueChange = {
                                    email = it
                                    emailError = null
                                })

                            if (targetPage == Route.REGISTER) {
                                Spacer(modifier = Modifier.height(Dimens.S25))

                                CustomTextField(
                                    icon = R.drawable.ic_profile,
                                    label = "Nama Lengkap",
                                    hintText = "Nama Lengkap",
                                    value = fullName,
                                    onValueChange = { fullName = it })
                            }

                            Spacer(modifier = Modifier.height(Dimens.S25))

                            CustomTextField(
                                icon = R.drawable.ic_lock,
                                label = "Password",
                                hintText = "Minimal 6 karakter",
                                value = password,
                                errorMessage = passwordError,
                                isPassword = true,
                                onValueChange = {
                                    password = it
                                    passwordError = null
                                })

                            Spacer(modifier = Modifier.height(Dimens.S45))

                            PrimaryButton(
                                text = if (targetPage == Route.LOGIN) "Masuk" else "Daftar",
                                modifier = Modifier.fillMaxWidth(),
                                color = primary,
                                textColor = surface,
                                isLoading = state is Resource.Loading,
                                onClick = {
                                    if (targetPage == Route.LOGIN) {
                                        if (email.isNotEmpty() && password.isNotEmpty()) {
                                            viewModel.login(LoginRequest(email, password))
                                        } else {
                                            scope.launch {
                                                snackbarHostState.showSnackbar(
                                                    message = "Semua field harus diisi"
                                                )
                                            }
                                        }
                                    } else {
                                        if (email.isNotEmpty() && password.isNotEmpty() && fullName.isNotEmpty()) {
                                            viewModel.register(
                                                RegisterRequest(
                                                    email,
                                                    fullName,
                                                    password
                                                )
                                            )
                                        } else {
                                            scope.launch {
                                                snackbarHostState.showSnackbar(
                                                    message = "Semua field harus diisi"
                                                )
                                            }
                                        }
                                    }
                                })

                            Spacer(modifier = Modifier.height(Dimens.S15))
                        }
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 16.dp),
            snackbar = { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = surface,
                    contentColor = primary,
                )
            }
        )
    }
}
