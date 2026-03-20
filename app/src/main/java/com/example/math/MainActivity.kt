package com.example.math

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleMathUI()
        }
    }
}

@Composable
fun SimpleMathUI() {

    var currentScreen by remember { mutableStateOf("home") }

    var total by remember { mutableStateOf(0) }
    var index by remember { mutableStateOf(1) }

    var a by remember { mutableStateOf(0) }
    var b by remember { mutableStateOf(0) }

    var inputAnswer by remember { mutableStateOf("") }

    var rightCount by remember { mutableStateOf(0) }
    var wrongCount by remember { mutableStateOf(0) }

    fun newQuestion() {
        a = Random.nextInt(1, 50)
        b = Random.nextInt(1, 50)
    }

    when (currentScreen) {

        // HOME SCREEN
        "home" -> {
            var questionCountText by remember { mutableStateOf("") }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Quick Math Quiz", style = MaterialTheme.typography.headlineMedium)

                Spacer(modifier = Modifier.height(30.dp))

                OutlinedTextField(
                    value = questionCountText,
                    onValueChange = { questionCountText = it },
                    label = { Text("How many questions?") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(30.dp))

                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                    onClick = {
                        if (questionCountText.isNotEmpty()) {
                            total = questionCountText.toInt()
                            index = 1
                            rightCount = 0
                            wrongCount = 0
                            newQuestion()
                            currentScreen = "quiz"
                        }
                    }
                ) {
                    Text("Begin")
                }
            }
        }

        // QUIZ SCREEN
        "quiz" -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Text("✔ $rightCount")
                    Text("✘ $wrongCount")
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        "Q $index of $total",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    Text(
                        "$a + $b = ?",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    OutlinedTextField(
                        value = inputAnswer,
                        onValueChange = { inputAnswer = it },
                        label = { Text("Answer") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }

                Column {

                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3)),
                        onClick = {
                            val correctAnswer = a + b

                            if (inputAnswer.toIntOrNull() == correctAnswer) {
                                rightCount++
                            } else {
                                wrongCount++
                            }

                            inputAnswer = ""

                            if (index < total) {
                                index++
                                newQuestion()
                            } else {
                                currentScreen = "done"
                            }
                        }
                    ) {
                        Text("Next Question")
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            currentScreen = "home"
                        }
                    ) {
                        Text("Exit")
                    }
                }
            }
        }

        // RESULT SCREEN
        "done" -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Final Score", style = MaterialTheme.typography.headlineLarge)

                Spacer(modifier = Modifier.height(25.dp))

                Text("Right answers: $rightCount")
                Text("Wrong answers: $wrongCount")

                Spacer(modifier = Modifier.height(25.dp))

                Button(
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800)),
                    onClick = {
                        currentScreen = "home"
                    }
                ) {
                    Text("Try Again")
                }
            }
        }
    }
}