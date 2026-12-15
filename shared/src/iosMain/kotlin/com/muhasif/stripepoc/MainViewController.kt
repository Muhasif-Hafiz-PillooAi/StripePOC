package com.muhasif.stripepoc

import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.window.ComposeUIViewController
import com.muhasif.stripepoc.payment.IosPaymentPresenter
import com.muhasif.stripepoc.payment.LocalIosPaymentPresenter
import platform.UIKit.UIViewController

fun MainViewController(presenter: IosPaymentPresenter): UIViewController =
    ComposeUIViewController {
        CompositionLocalProvider(LocalIosPaymentPresenter provides presenter) { App() }
    }


