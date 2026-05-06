package com.example.ha1mp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun Game(model: MainViewModel, key: Int,reset:()->Unit, isPause: Boolean, setPause: (Boolean) -> Unit) {
    key(key) {
        val player by remember { mutableStateOf(model.player) }
        var newTime by remember(key) { mutableLongStateOf(System.nanoTime()) }
        var timeLast: Long by remember { mutableStateOf(0) }
        var Time by remember(key) { mutableStateOf(0f) }
        var capTime by remember { mutableStateOf(180) }
        var deltatime by remember { mutableStateOf(0f) }
        Box(Modifier.Companion.fillMaxSize().pointerInput(player) {
            this.detectHorizontalDragGestures { change, dragAmount ->
                player.x += dragAmount
            }
        }) {
            Column() {
                Box() {
                    Row() {
                        IconButton(
                            onClick = { setPause(!isPause) },
                            modifier = Modifier.Companion.size(40.dp)
                        ) {
                            painterResource(R.drawable.stop)
                        }

                        Column() {
                            Box() {
                                Image(painterResource(R.drawable.title_bg), null)
                                Row {
                                    Icon(painterResource(R.drawable.board), null)
                                    Text(player.points.toString())
                                }
                            }
                            Box() {
                                Image(painterResource(R.drawable.title_bg), null)
                                Row {
                                    Icon(painterResource(R.drawable.life), null)
                                    Text(player.Lives.toString())

                                }
                            }
                            Text("${(capTime - Time).toInt()}")
                        }

                    }


                }
            }
            LaunchedEffect(isPause) {
                timeLast = newTime
                while (Time < capTime) {
                    if (!isPause) {
                        newTime = System.nanoTime()
                        deltatime = (newTime - timeLast) / 1_000_000_000f
                        timeLast = newTime
                        Time += deltatime / 25
                    }
                    delay(16)
                }
                model.isTimeOut = true
            }
            model.redrawDT(deltatime)
            if (isPause) {
                Column(
                    modifier = Modifier.Companion
                        .fillMaxSize(),
                    horizontalAlignment = Alignment.Companion.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Box() {
                        var isRestart by remember { mutableStateOf(false) }
                        var isExit by remember { mutableStateOf(false) }
                        Text("Game pause")
                        IconButton(onClick = { setPause(false) }) {
                            Icon(
                                painterResource(R.drawable.play), null
                            )
                        }
                        IconButton(onClick = { isRestart = true }) {
                            Icon(
                                painterResource(R.drawable.restart), null
                            )
                        }
                        IconButton(onClick = { isExit = true }) {
                            Icon(
                                painterResource(R.drawable.out), null
                            )
                        }
                        Column(Modifier.Companion.background(Color.Companion.White)) {
                            if (isExit) {
                                Text("exit?")
                                Row() {
                                    Button(onClick = { isExit = !isExit }) { Text("no") }
                                    Button(onClick = { model.navigateTo(Screens.Home) }) { Text("yes") }
                                }
                            } else if (isRestart) {
                                Text("Restart")
                                Row() {
                                    Button(onClick = { isRestart = !isRestart }) { Text("no") }
                                    Button(onClick = { reset()}) { Text("yes") }
                                }

                            }
                        }
                    }
                }
            }
        }
    }
}