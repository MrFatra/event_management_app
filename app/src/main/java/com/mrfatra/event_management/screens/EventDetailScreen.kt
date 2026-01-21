package com.mrfatra.event_management.screens

import TicketDialogCard
import android.content.Intent
import android.net.Uri
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.ConfirmDialog
import com.mrfatra.event_management.components.IconWithLabel
import com.mrfatra.event_management.components.PrimaryButton
import com.mrfatra.event_management.components.RatingDialog
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.components.core.TextSmall
import com.mrfatra.event_management.models.payment.PaymentResponse
import com.mrfatra.event_management.models.rating.EventRatingRequest
import com.mrfatra.event_management.presentations.EventViewModel
import com.mrfatra.event_management.presentations.PaymentViewModel
import com.mrfatra.event_management.presentations.RatingViewModel
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.stores.TokenDataStore
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.error100
import com.mrfatra.event_management.ui.themes.error500
import com.mrfatra.event_management.ui.themes.gradientBlue
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.secondary
import com.mrfatra.event_management.ui.themes.success500
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.ui.themes.warning100
import com.mrfatra.event_management.ui.themes.warning500
import com.mrfatra.event_management.utils.Resource
import com.mrfatra.event_management.utils.dateFormat
import com.mrfatra.event_management.utils.timeFormat
import com.mrfatra.event_management.utils.titlecase
import androidx.core.net.toUri

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun EventDetailScreen(
    id: String,
    navController: NavController,
    eventViewModel: EventViewModel = viewModel(factory = EventViewModel.Factory),
    ratingViewModel: RatingViewModel = viewModel(factory = RatingViewModel.Factory),
    paymentViewModel: PaymentViewModel = viewModel(factory = PaymentViewModel .Factory),
) {
    val context = LocalContext.current
    val tokenDataStore = remember { TokenDataStore(context) }
    val token by tokenDataStore.token.collectAsState(initial = null)

    val event by eventViewModel.event.collectAsState()

    val paymentState by paymentViewModel.paymentState.collectAsState()

    val registerState by eventViewModel.registerEvent.collectAsState()
    val unregisterState by eventViewModel.unregisterEvent.collectAsState()

    val ratingState by ratingViewModel.rating.collectAsState()

    val scrollState = rememberScrollState()

    var showRatingDialog by remember { mutableStateOf(false) }
    var showUnregisterDialog by remember { mutableStateOf(false) }
    var showRegisterDialog by remember { mutableStateOf(false) }
    var showSuccessRegisterDialog by remember { mutableStateOf(false) }
    var showSuccessUnregisterDialog by remember { mutableStateOf(false) }
    var showSuccessRatingDialog by remember { mutableStateOf(false) }
    var showLoginRequiredDialog by remember { mutableStateOf(false) }
    var showTicketDialog by remember { mutableStateOf(false) }

    // Middleware function
    val checkAuthThenAction = { action: () -> Unit ->
        if (token != null) {
            action()
        } else {
            showLoginRequiredDialog = true
        }
    }

    LaunchedEffect(id) {
        eventViewModel.loadEventById(id)
    }

    LaunchedEffect(registerState) {
        if (registerState is Resource.Success) {
            showSuccessRegisterDialog = true
            eventViewModel.loadEventById(id)
        }
    }

    LaunchedEffect(unregisterState) {
        if (unregisterState is Resource.Success) {
            showSuccessUnregisterDialog = true
            eventViewModel.loadEventById(id)
        }
    }

    LaunchedEffect(ratingState) {
        if (ratingState is Resource.Success) {
            showRatingDialog = false
            eventViewModel.loadEventById(id)
        }
    }

    LaunchedEffect(paymentState) {
        if (paymentState is Resource.Success) {
            val url = "https://app.sandbox.midtrans.com/snap/v2/vtweb/${(paymentState as Resource.Success<PaymentResponse>).data.snap_token}"
            val intent = Intent(Intent.ACTION_VIEW, url.toUri())
            context.startActivity(intent)
            paymentViewModel.resetPaymentState()
        }
    }

    if (showLoginRequiredDialog) {
        ConfirmDialog(
            show = true,
            title = "Login Diperlukan",
            message = "Silakan login terlebih dahulu untuk melakukan aksi ini.",
            confirmText = "Login Sekarang",
            dismissText = "Batal",
            onConfirm = {
                showLoginRequiredDialog = false
                navController.navigate(Route.LOGIN)
            },
            onDismiss = { showLoginRequiredDialog = false }
        )
    }

    if (showRatingDialog) {
        RatingDialog(
            loading = ratingState is Resource.Loading,
            show = true,
            onDismiss = { showRatingDialog = false },
            onSubmit = { rating, comment ->
                val request = EventRatingRequest(rating, comment)
                ratingViewModel.rateEvent(id, request)
                showSuccessRatingDialog = true
            }
        )
    }

    if (showUnregisterDialog) {
        ConfirmDialog(
            loading = unregisterState is Resource.Loading,
            show = true,
            title = "Batalkan Registrasi",
            message = "Apakah Anda yakin ingin membatalkan registrasi dari event ini?",
            dismissText = "Batal",
            onDismiss = { showUnregisterDialog = false },
            onConfirm = {
                eventViewModel.unregisterToEvent(id)
                showUnregisterDialog = false
            },
        )
    }

    if (showSuccessRatingDialog) {
        ConfirmDialog(
            show = true,
            title = "Terima Kasih 😊",
            message = "Terima kasih sudah meluangkan waktu untuk memberi penilaian.",
            confirmText = "Tutup",
            onConfirm = {
                showSuccessRatingDialog = false
            },
            onDismiss = {},
        )
    }

    if (showRegisterDialog) {
        ConfirmDialog(
            loading = registerState is Resource.Loading,
            show = true,
            title = "Konfirmasi",
            message = "Apakah Anda yakin ingin mengikuti event ini?",
            dismissText = "Batal",
            onDismiss = { showRegisterDialog = false },
            onConfirm = {
                eventViewModel.registerToEvent(id)
                showRegisterDialog = false
            },
        )
    }

    if (showSuccessRegisterDialog) {
        ConfirmDialog(
            show = true,
            title = "Berhasil",
            message = "Anda berhasil mendaftar ke event ini.",
            confirmText = "Tutup",
            onConfirm = {
                showSuccessRegisterDialog = false
            },
            onDismiss = {},
        )
    }

    if (showSuccessUnregisterDialog) {
        ConfirmDialog(
            show = true,
            title = "Berhasil",
            message = "Anda berhasil membatalkan registrasi dari event ini.",
            confirmText = "Tutup",
            onConfirm = {
                showSuccessUnregisterDialog = false
            },
            onDismiss = {},
        )
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        when (val resource = event) {
            is Resource.Idle -> {}

            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.S20),
                    contentAlignment = Alignment.Center
                ) {
                    BaseText(text = resource.message!!)
                }
            }

            is Resource.Success -> {
                val data = resource.data

                if (showTicketDialog) {
                    TicketDialogCard(
                        show = true,
                        ticketCode = data.registration?.payment?.order_id ?: "-",
                        onDismiss = { showTicketDialog = false }
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(bottom = 88.dp) // space for button
                ) {

//            TOP
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.ic_back),
                            contentDescription = "Back",
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .size(24.dp)
                                .clickable { navController.popBackStack() }
                        )

                        TextHead("Detail Event")
                    }

//            HERO IMAGE
                    Box(
                        modifier = Modifier
                            .width(360.dp)
                            .height(385.dp)
                            .clip(
                                RoundedCornerShape(
                                    topEnd = Dimens.S35,
                                    bottomEnd = Dimens.S35
                                )
                            )
                            .background(gradientBlue)
                            .padding(Dimens.S20)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(100),
                            color = secondary,
                            modifier = Modifier.align(Alignment.TopEnd)
                        ) {
                            TextSmall(
                                data.event_type.titlecase(),
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }

//            CONTENT
                    Column(
                        modifier = Modifier.padding(Dimens.S20),
                        verticalArrangement = Arrangement.spacedBy(Dimens.S20)
                    ) {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(Dimens.S5)) {
                                TextHead(data.title)

                                Spacer(modifier = Modifier.height(Dimens.S5))

                                IconWithLabel(
                                    if (data.is_online && data.location.isNullOrEmpty()) "Online" else data.location
                                        ?: "Unknown", R.drawable.ic_location
                                )
                                IconWithLabel(dateFormat(data.start_date), R.drawable.ic_calendar)
                                IconWithLabel(
                                    timeFormat(data.start_time),
                                    R.drawable.ic_clock
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(100),
                                color = warning100,
                                modifier = Modifier.clickable(
                                    indication = null,
                                    interactionSource = remember { MutableInteractionSource() }
                                ) {
                                    if (!data.rated_by_user) {
                                        checkAuthThenAction {
                                            showRatingDialog = true
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    painter = painterResource(if (data.rated_by_user) R.drawable.ic_start_checked else R.drawable.ic_star),
                                    contentDescription = "Favorite",
                                    tint = warning500,
                                    modifier = Modifier
                                        .padding(Dimens.S10)
                                        .size(Dimens.iconRegularSize)
                                )
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                            TextHead("Pembicara:")

                            data.speakers.forEach { eventSpeaker ->
                                BaseTextSecondary("- ${eventSpeaker.name}")
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                            TextHead("Deskripsi Acara:")

                            BaseTextSecondary(data.description ?: "Tidak ada deskripsi acara.")
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                            TextHead("Keuntungan:")

                            data.benefits?.forEach { benefit ->
                                IconWithLabel(
                                    benefit,
                                    R.drawable.ic_check,
                                    color = success500
                                )
                            }
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.BottomCenter
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(surface)
                            .padding(vertical = Dimens.S15, horizontal = Dimens.S20),
                        horizontalArrangement = Arrangement.spacedBy(Dimens.S10),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        PrimaryButton(
                            isLoading = paymentState is Resource.Loading,
                            text = if (data.payable) {
                                "Bayar Sekarang"
                            } else if (data.is_registered) {
                                "Lihat Tiket"
                            } else {
                                "Daftar Sekarang"
                            },
                            onClick = {
                                if (data.payable) {
//                                    TODO Handle payment integration (snap)
                                    paymentViewModel.getPaymentToken(data.registration?.id.toString())
                                } else if (data.is_registered) {
                                    showTicketDialog = true
                                } else {
                                    checkAuthThenAction {
                                        showRegisterDialog = true
                                    }
                                }
                            },
                            modifier = Modifier
                                .weight(2f)
                        )

                        if (data.is_registered || data.payable) {
                            Surface(
                                shape = RoundedCornerShape(100),
                                color = error100,
                                modifier = Modifier.clickable(
                                    indication = null,
                                    interactionSource = remember { MutableInteractionSource() }
                                ) {
                                    showUnregisterDialog = !showUnregisterDialog
                                }
                            ) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_remove),
                                    contentDescription = "Remove",
                                    tint = error500,
                                    modifier = Modifier
                                        .padding(Dimens.S10)
                                        .size(Dimens.iconRegularSize),
                                )
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(100),
                            color = secondary,
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.ic_share),
                                contentDescription = "Share",
                                tint = primary,
                                modifier = Modifier
                                    .padding(Dimens.S10)
                                    .size(Dimens.iconRegularSize)
                                    .clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }
                                    ) {
                                        val shareText = """
                                        🎉 Ikutan event seru, yuk!

                                        📌 ${data.title}
                                        📅 ${dateFormat(data.start_date)}
                                        ⏰ ${timeFormat(data.start_time)}
                                        📍 ${if (data.is_online) "Online" else data.location ?: "Lokasi belum ditentukan"}

                                        Jangan sampai ketinggalan! 🚀
                                    """.trimIndent()

                                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }

                                        val shareIntent = Intent.createChooser(
                                            sendIntent,
                                            "Bagikan event"
                                        )

                                        navController.context.startActivity(shareIntent)
                                    },
                            )
                        }
                    }
                }
            }
        }
    }
}
