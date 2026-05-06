package com.example.ha1mp

import android.app.Application
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.util.fastForEach
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import kotlin.collections.forEach
import kotlin.random.Random

class MainViewModel(application: Application) : AndroidViewModel(application) {
    val loader =Loader(application.baseContext)
    var currentScreen by mutableStateOf(Screens.Home)
    val random = Random.Default
    var keyd by  mutableStateOf(0)
    fun navigateTo(screen: Screens) {
        currentScreen = screen
    }

    val variance = mutableStateListOf<FallingObject>().apply {
        add(Prefabs.i1)
        add(Prefabs.i2)
        add(Prefabs.i3)
        add(Prefabs.i4)
    }
    var isTimeOut by mutableStateOf(false)
    var player = Player(5f, 500f)
    var props = mutableStateListOf<FallingObject>()
    fun SpawnNew() {

        val isSpawned = random.nextInt(0, 10) >= 8f
        if (isSpawned) {
            val posX = random.nextFloat().coerceIn(0.1f, 0.9f)*300f
            val variant = variance.random(random)
            val prop = FallingObject(
                originX = posX,
                points = variant.points,
                Health = variant.health
            )
            despawn()
            props.add(prop)

        }
    }
    fun despawn(){
        props.removeAll{ it.enabled==false}
    }

    @Composable
    fun redrawDT(deltatime: Float = 1f) {
        player.Draw()
        props.forEach {
            it.Move(deltatime)
            it.Draw() }

        LaunchedEffect(deltatime) {
            val toDelete = mutableStateListOf<FallingObject>()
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
        SpawnNew()
        if(player.Lives<=0||isTimeOut){
            loader.load()
            keyd++
            navigateTo(Screens.gameOver)
        }
    }
    fun resetPlayer(){
        player= Player(5f, 500f)
    }

}
class Loader(context: Context){
    val scoresPreffs = context.getSharedPreferences("Scores",Context.MODE_PRIVATE)


    var currentScores = mutableStateListOf<Scores>()
    fun load(){
        var currentScoresUndes = scoresPreffs.all
        currentScores.clear()
        currentScoresUndes.forEach { (name, score) ->
            currentScores.add(Scores(name,score as Int))
        }
    }
    fun save(){
        scoresPreffs.edit {
            clear()
            currentScores.forEach {
            putInt(it.name,it.score)}
        }
    }
}
data class Scores(
    val name: String,
    val score: Int
)