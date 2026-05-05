package com.example.ha1mp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.ha1mp.ui.theme.Ha1mpTheme
import kotlinx.coroutines.delay


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val model = MainViewModel(this.application)
        setContent {
            Ha1mpTheme {
                Navigation(model)

            }
        }
    }
}

@Composable
fun Navigation(model: MainViewModel) {
    var isPause by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
        Image(
            painter = painterResource(R.drawable.bottom_bg),
            null,
            modifier = Modifier.fillMaxWidth()
        )

        when (model.currentScreen) {
            Screens.Home -> {
                Home(model)
            }

            Screens.Username -> {
                Username(model, { username = it })
            }

            Screens.gameOver -> {}
            Screens.Game -> {
                Game(model, isPause, { isPause = it })
            }

            Screens.Ranking -> {}
        }

        Image(
            painter = painterResource(R.drawable.bottom_bg),
            null,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun Home(model: MainViewModel) {

    Column() {
        Text("French dessert collector")
        TextButton(onClick = { model.navigateTo(Screens.Username) }) {
            Text(" - Game Start - ")
        }
    }

}

@Composable
fun Username(model: MainViewModel, setUS: (String) -> Unit) {
    val textFieldState = rememberTextFieldState()
    Column(
    ) {
        Text("PlayerName")
        OutlinedTextField(textFieldState)
        Button(onClick = {
            setUS(textFieldState.text.toString())
            model.navigateTo(Screens.Game)
        }) {
            Text("Submit")
        }
    }
}

@Composable
fun Game(model: MainViewModel, isPause: Boolean, setPause: (Boolean) -> Unit) {
    var remKey by remember { mutableStateOf(0) }
    key(remKey) {
        val player by remember { mutableStateOf(model.player) }
        var newTime by remember { mutableLongStateOf(System.nanoTime()) }
        var timeLast: Long by remember { mutableStateOf(0) }
        var Time: Int by remember { mutableStateOf(0) }
        var capTime by remember { mutableStateOf(50) }
        var deltatime by remember { mutableStateOf(0f) }
        Box(Modifier.fillMaxSize().pointerInput(player) {
            this.detectHorizontalDragGestures { change, dragAmount ->
                player.x += dragAmount
            }

        }) {
            Column() {
                Box() {
                    Row() {
                        Column() {
                            Image(painterResource(R.drawable.title_bg), null)
                            Row {
                                Icon(painterResource(R.drawable.board), null)
                                Text(player.points.toString())
                            }
                            Image(painterResource(R.drawable.title_bg), null)
                            Row {
                                Icon(painterResource(R.drawable.life), null)
                                Text(player.Lives.toString())

                            }
                            Text("${capTime - Time}")
                        }
                    }

                    IconButton(onClick = { setPause(!isPause) }) {
                        painterResource(R.drawable.stop)
                    }

                }
            }
            LaunchedEffect(isPause) {
                while (Time <capTime) {

                    if (!isPause) {
                        newTime = System.nanoTime()
                        deltatime = (newTime - timeLast) / 1_000_000_000f
                        timeLast = newTime

                    }
                    delay(16)
                }
            }
            model.redrawDT(deltatime)
            if (isPause) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        ,
                    horizontalAlignment = Alignment.CenterHorizontally,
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
                        Column(Modifier.background(Color.White)) {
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
                                    Button(onClick = { remKey++ }) { Text("yes") }
                                }

                            }
                        }
                    }
                }
            }
        }
    }
}