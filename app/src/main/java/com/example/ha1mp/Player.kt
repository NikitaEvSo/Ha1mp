package com.example.ha1mp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class Player(xf: Float, yf: Float) {
    var x by  mutableStateOf(xf)
    val y = yf
    var Lives by mutableStateOf(3)
    var points by mutableStateOf(0)
    fun addPoints(amount: Int = 0) {
        points += amount
    }

    @Composable
    fun Draw() {
        Box(
            Modifier.Companion
                .width(100.dp)
                .height(100.dp)
                .offset(x.dp, y.dp)
                .background(Color.Companion.Green)
        )
    }
}