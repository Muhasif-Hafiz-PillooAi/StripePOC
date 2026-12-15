package com.example.shop.checkout


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shop.payment.FakePaymentBackend
import com.muhasif.stripepoc.payment.PaymentOutcome
import com.example.shop.payment.rememberPaymentLauncher
import com.muhasif.stripepoc.PilloAiBrand
import com.muhasif.stripepoc.PilloAiLogo
import com.muhasif.stripepoc.checkout.CheckoutState
import com.muhasif.stripepoc.checkout.CheckoutViewModel

@Composable
fun CheckoutScreen(
    viewModel: CheckoutViewModel = viewModel { CheckoutViewModel(FakePaymentBackend()) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val launcher = rememberPaymentLauncher(viewModel::onPaymentResult)

    val ready = state as? CheckoutState.ReadyToPay
    LaunchedEffect(ready) {
        if (ready != null) {
            viewModel.onSheetLaunched()
            launcher.launch(ready.session)
        }
    }

    val busy = state is CheckoutState.Loading || state is CheckoutState.ReadyToPay || state is CheckoutState.Paying
    val outcome = (state as? CheckoutState.Finished)?.outcome
    val paid = outcome == PaymentOutcome.Completed

    Column(
        modifier = Modifier.fillMaxSize().background(PilloAiBrand.Background)
            .safeDrawingPadding().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(32.dp))
        PilloAiLogo()
        Spacer(Modifier.height(12.dp))
        Text(PilloAiBrand.NAME, fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            fontWeight = FontWeight.Bold, color = PilloAiBrand.TextPrimary)
        Text("Secure checkout", color = PilloAiBrand.TextSecondary)

        Spacer(Modifier.height(32.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = PilloAiBrand.Surface),
        ) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Order summary", color = PilloAiBrand.TextSecondary)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Pilloo Ai plan", color = PilloAiBrand.TextPrimary)
                    // Display only. Keep equal to your test PaymentIntent amount.
                    Text("$10.99", fontWeight = FontWeight.Bold, color = PilloAiBrand.TextPrimary)
                }
            }
        }

        Spacer(Modifier.weight(1f))

        when (outcome) {
            PaymentOutcome.Completed -> Text("Payment submitted. Thank you!", color = PilloAiBrand.TextPrimary)
            PaymentOutcome.Canceled -> Text("Payment canceled.", color = PilloAiBrand.TextSecondary)
            is PaymentOutcome.Failed -> Text(outcome.message, color = MaterialTheme.colorScheme.error)
            null -> Unit
        }
        Spacer(Modifier.height(12.dp))

        Button(
            onClick = { viewModel.checkout(orderId = "demo-order-1") },
            enabled = !busy && !paid,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PilloAiBrand.Primary, contentColor = PilloAiBrand.OnPrimary),
        ) {
            if (busy) CircularProgressIndicator(Modifier.size(24.dp), color = PilloAiBrand.OnPrimary, strokeWidth = 2.dp)
            else Text(if (paid) "Paid" else "Pay $10.99", fontWeight = FontWeight.SemiBold)
        }
    }
}