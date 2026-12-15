package com.muhasif.stripepoc.checkout

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.muhasif.stripepoc.payment.PaymentBackend
import com.muhasif.stripepoc.models.CheckoutState
import com.muhasif.stripepoc.models.PaymentOutcome
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CheckoutViewModel(private val backend: PaymentBackend) : ViewModel() {
    private val _state = MutableStateFlow<CheckoutState>(CheckoutState.Idle)
    val state: StateFlow<CheckoutState> = _state.asStateFlow()

    fun checkout(orderId: String) {
        val current = _state.value
        if (current != CheckoutState.Idle && current !is CheckoutState.Finished) return // No double taps

        _state.value = CheckoutState.Loading
        viewModelScope.launch {
            backend.createPaymentSession(orderId)
                .onSuccess { _state.value = CheckoutState.ReadyToPay(it) }
                .onFailure {
                    val message = it.message ?: "Could not start the payment"
                    _state.value = CheckoutState.Finished(PaymentOutcome.Failed(message))
                }
        }
    }

    fun onSheetLaunched() {
        _state.value = CheckoutState.Paying
    }

    fun onPaymentResult(outcome: PaymentOutcome) {
        _state.value = CheckoutState.Finished(outcome)
    }
}
