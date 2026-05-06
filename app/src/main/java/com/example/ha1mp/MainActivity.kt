package com.example.ha1mp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.ha1mp.ui.theme.Ha1mpTheme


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

            Screens.gameOver -> {
                Column(Modifier.fillMaxSize()) {
                    Text("Game over")
                    Row() {
                        Image(painterResource(R.drawable.baguette_box),null)
                        Image(painterResource(R.drawable.bone_box),null)
                    }
                    Text("Score:${model.player.points}")
                    Button(onClick = {model.loader.currentScores.add(Scores(username,model.player.points))
                        model.loader.save()
                        model.loader.load()
                    model.navigateTo(Screens.Ranking)}) { }
                }
            }
            Screens.Game -> {

                Game(model, model.keyd,{model.keyd++},isPause) { isPause = it }
            }

            Screens.Ranking -> {
                Column(Modifier.fillMaxSize()) {
                    Text("Ranks")
                    Text("Rank  Name  Time  Score")

                    LazyColumn() {
                        itemsIndexed(model.loader.currentScores.sortedByDescending { it.score }) { index, item ->
                            Row() {
                                Text(index.toString())
                                Text(item.name)
                                Text("5:10")
                                Text(item.score.toString())
                            }
                        }
                    }
                    Button(onClick = { model.navigateTo(Screens.Username) }) { Text("try again") }
                }
            }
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

