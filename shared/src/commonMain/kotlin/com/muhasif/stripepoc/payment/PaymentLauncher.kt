package com.muhasif.stripepoc.payment

import androidx.compose.runtime.Composable
import com.muhasif.stripepoc.models.PaymentOutcome
import com.muhasif.stripepoc.models.PaymentSession

fun interface PaymentLauncher {
    fun launch(session: PaymentSession)
}

@Composable
expect fun rememberPaymentLauncher(onResult: (PaymentOutcome) -> Unit): PaymentLauncher
