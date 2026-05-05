package com.example.ha1mp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class FallingObject(originX: Float = 10f, points: Int, Health: Int) {
    var x by mutableStateOf(originX)
    var y by mutableStateOf(0f)
    val points =points
    val health = Health
    fun Move(deltatime: Float){
        y += 300f*deltatime
    }
    @Composable
    fun Draw(){
        Box(modifier = Modifier.width(20.dp).height(20.dp).offset(x = x.dp, y = y.dp).background(Color.Red)) {

        }
    }

}