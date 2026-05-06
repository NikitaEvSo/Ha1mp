package com.example.ha1mp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class FallingObject(originX: Float = 10f, points: Int, Health: Int) {
    var x by mutableStateOf(originX)
    var y by mutableStateOf(0f)
    val points = points
    val health = Health
    var enabled by mutableStateOf(true)

    fun Move(deltatime: Float) {
        y += 300f * deltatime
    }

    @Composable
    fun Draw() {
        if (enabled) Box(
            modifier = Modifier
                .width(20.dp)
                .height(20.dp)
                .offset(x = x.dp, y = y.dp)
                .background(
                    Color(
                        113, 255 / health, 24 + points, 255
                    )
                )
        ) {}
        LaunchedEffect(enabled) {
            delay(4000)
            enabled = false
        }
    }

}