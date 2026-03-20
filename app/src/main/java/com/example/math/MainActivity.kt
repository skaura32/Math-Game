package com.example.math

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MathGameApp()
        }
    }
}

@Composable
fun MathGameApp() {

    var screen by remember { mutableStateOf("start") }

    var totalQuestions by remember { mutableStateOf(0) }
    var currentQuestion by remember { mutableStateOf(1) }

    var num1 by remember { mutableStateOf(0) }
    var num2 by remember { mutableStateOf(0) }

    var userAnswer by remember { mutableStateOf("") }

    var correct by remember { mutableStateOf(0) }
    var wrong by remember { mutableStateOf(0) }

    fun generateQuestion() {
        num1 = Random.nextInt(1, 50)
        num2 = Random.nextInt(1, 50)
    }

    when (screen) {

        // 🔹 START SCREEN
        "start" -> {
            var input by remember { mutableStateOf("") }

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Math Game", style = MaterialTheme.typography.headlineMedium)

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = input,
                    onValueChange = { input = it },
                    label = { Text("Number of Questions") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    if (input.isNotEmpty()) {
                        totalQuestions = input.toInt()
                        currentQuestion = 1
                        correct = 0
                        wrong = 0
                        generateQuestion()
                        screen = "question"
                    }
                }) {
                    Text("Start")
                }
            }
        }

        // 🔹 QUESTION SCREEN
        "question" -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {

                // Score
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Correct: $correct")
                    Text("Wrong: $wrong")
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        "Question $currentQuestion / $totalQuestions",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        "$num1 + $num2 = ?",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = userAnswer,
                        onValueChange = { userAnswer = it },
                        label = { Text("Your Answer") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )
                }

                Column {

                    Button(
                        onClick = {
                            val answer = num1 + num2

                            if (userAnswer.toIntOrNull() == answer) {
                                correct++
                            } else {
                                wrong++
                            }

                            userAnswer = ""

                            if (currentQuestion < totalQuestions) {
                                currentQuestion++
                                generateQuestion()
                            } else {
                                screen = "result"
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Next")
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedButton(
                        onClick = {
                            screen = "start"
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cancel")
                    }
                }
            }
        }

        // 🔹 RESULT SCREEN
        "result" -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("Result", style = MaterialTheme.typography.headlineLarge)

                Spacer(modifier = Modifier.height(20.dp))

                Text("Correct: $correct")
                Text("Wrong: $wrong")

                Spacer(modifier = Modifier.height(20.dp))

                Button(onClick = {
                    screen = "start"
                }) {
                    Text("Play Again")
                }
            }
        }
    }
}