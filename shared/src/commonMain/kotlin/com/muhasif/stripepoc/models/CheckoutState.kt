package com.muhasif.stripepoc.models

sealed interface CheckoutState {
    data object Idle : CheckoutState
    data object Loading : CheckoutState
    data class ReadyToPay(val session: PaymentSession) : CheckoutState
    data object Paying : CheckoutState
    data class Finished(val outcome: PaymentOutcome) : CheckoutState
}
