package com.example.shop.payment

import androidx.compose.runtime.Composable
import com.muhasif.stripepoc.payment.PaymentOutcome
import com.muhasif.stripepoc.payment.PaymentSession

fun interface PaymentLauncher {
    fun launch(session: PaymentSession)
}

@Composable
expect fun rememberPaymentLauncher(onResult: (PaymentOutcome) -> Unit): PaymentLauncher
