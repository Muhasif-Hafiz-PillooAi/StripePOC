package com.muhasif.stripepoc

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import com.muhasif.stripepoc.checkout.CheckoutScreen

@Composable
fun App() {
    MaterialTheme {
        Surface { CheckoutScreen() }
    }
}

