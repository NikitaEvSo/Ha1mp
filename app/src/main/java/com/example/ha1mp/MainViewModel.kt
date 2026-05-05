package com.example.ha1mp

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import kotlin.collections.forEach
import kotlin.random.Random

class MainViewModel(application: Application) : AndroidViewModel(application) {
    var currentScreen by mutableStateOf(Screens.Home)
    fun navigateTo(screen: Screens) {
        currentScreen = screen
    }
    var isCollided by mutableStateOf(false)

    val variance = mutableStateListOf<FallingObject>().apply {
        add(Prefabs.i1)
        add(Prefabs.i2)
        add(Prefabs.i3)
    }
    val player = Player(5f, 500f)
    var props = mutableStateListOf<FallingObject>()
    fun SpawnNew() {
        val random = Random.Default
        val isSpawned = random.nextInt(0, 10) == 2
        if (isSpawned) {
            val posX = random.nextFloat().coerceIn(0.1f, 0.9f)*300f
            val variant = variance.random(random)
            val prop = FallingObject(
                originX = posX,
                points = variant.points,
                Health = variant.health
            )
            props.add(prop)
        }
    }

    @Composable
    fun redrawDT(deltatime: Float = 1f) {
        player.Draw()
        props.forEach {
            it.Move(deltatime)
            it.Draw() }

        LaunchedEffect(player.x,deltatime) {
            var toDelete = mutableStateListOf<FallingObject>()
            props.forEach {
                if (
                    it.x in player.x-100 .. player.x+100&& it.y in player.y-40.. player.y+40
                )
                {
                    player.points+=it.points
                    player.Lives+=it.health
                    toDelete.add(it)
                }
            }
            props.removeAll(toDelete)
            toDelete.clear()
        }
        if(player.Lives==0){
            navigateTo(Screens.gameOver)
        }
    }

}