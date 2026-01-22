import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextTitle
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.border
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.surface

@Composable
fun TicketDialogCard(
    ticketCode: String,
    show: Boolean,
    onDismiss: () -> Unit,
) {
    if (!show) return

    AlertDialog(
        shape = RoundedCornerShape(Dimens.S20),
        containerColor = surface,
        onDismissRequest = onDismiss,
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(Dimens.S20),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Card(
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(Dimens.S1, border),
                    colors = CardDefaults.cardColors(containerColor = surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BaseText(text = "Kode Tiket", fontSize = 12.sp)
                        Spacer(Modifier.height(8.dp))
                        BaseText(
                            text = ticketCode,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                BaseTextSecondary(
                    text = "Ketuk overlay atau tekan tombol kembali untuk menutup",
                    textAlign = TextAlign.Center
                )
            }
        },
        confirmButton = {}
    )
}
