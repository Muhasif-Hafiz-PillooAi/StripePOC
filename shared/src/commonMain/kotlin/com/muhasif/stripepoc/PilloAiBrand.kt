package com.muhasif.stripepoc


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object PilloAiBrand {
    const val NAME = "Pilloo Ai"

    val Primary = Color(0xFF3385ff)
    val OnPrimary = Color(0xFFFFFFFF)
    val Background = Color(0xFFF7F6FB)
    val Surface = Color(0xFFFFFFFF)
    val TextPrimary = Color(0xFF1B1830)
    val TextSecondary = Color(0xFF6E6B80)
}

/** Placeholder logo. Swap the body for painterResource(Res.drawable.pilloo_logo) later. */
@Composable
fun PilloAiLogo(size: Dp = 72.dp, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(size).clip(CircleShape).background(PilloAiBrand.Primary),
        contentAlignment = Alignment.Center,
    ) {
        Text("P", color = PilloAiBrand.OnPrimary, fontSize = (size.value * 0.5f).sp, fontWeight = FontWeight.Bold)
    }
}