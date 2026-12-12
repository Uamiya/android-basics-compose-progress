package com.example.unscramble

import android.annotation.SuppressLint
import androidx.activity.ComponentActivity
import android.app.Activity
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.unscramble.ui.theme.GameViewModel
import com.example.unscramble.ui.theme.UnscrambleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Здесь должно быть название твоей темы (обычно оно совпадает с названием проекта)
            UnscrambleTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameScreen() // Запускаем наш экран игры
                }
            }
        }
    }
}
@Composable
fun GameScreen(
    gameViewModel: GameViewModel = viewModel()
) {
    val gameUiState by gameViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Whose Eyes?",
            fontSize = 30.sp,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        GameLayout(
            currentImageRes = gameUiState.currentImageRes, // Передаем картинку
            isGuessWrong = gameUiState.isGuessedWordWrong,
            userGuess = gameViewModel.userGuess,
            onUserGuessChanged = { gameViewModel.updateUserGuess(it) },
            onKeyboardDone = { gameViewModel.checkUserGuess() },
            wordCount = gameUiState.currentWordCount,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { gameViewModel.checkUserGuess() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Submit")
            }
            Spacer(modifier = Modifier.width(16.dp))
            OutlinedButton(
                onClick = { gameViewModel.skipWord() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Skip")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Score: ${gameUiState.score}",
            fontSize = 20.sp,
            modifier = Modifier.padding(16.dp)
        )
    }

    if (gameUiState.isGameOver) {
        FinalScoreDialog(
            score = gameUiState.score,
            onPlayAgain = { gameViewModel.resetGame() }
        )
    }
}

@Composable
fun GameLayout(
    currentImageRes: Int, // <--- Изменили тип на Int (ID ресурса)
    isGuessWrong: Boolean,
    userGuess: String,
    onUserGuessChanged: (String) -> Unit,
    onKeyboardDone: () -> Unit,
    wordCount: Int,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Character $wordCount of 10",
                modifier = Modifier.align(Alignment.End)
            )

            // ВМЕСТО ТЕКСТА ТЕПЕРЬ КАРТИНКА
            Image(
                painter = painterResource(id = currentImageRes),
                contentDescription = "Character Eyes",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .padding(vertical = 24.dp)
                    .fillMaxWidth()
                    .height(200.dp)
                    .size(200.dp) // Размер картинки
                    .clip(RoundedCornerShape(16.dp)) // Закругляем края
            )

            Text(
                text = "Guess the character by the eyes!",
                textAlign = TextAlign.Center
            )
            OutlinedTextField(
                value = userGuess,
                onValueChange = onUserGuessChanged,
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                isError = isGuessWrong,
                label = {
                    if (isGuessWrong) Text("Wrong character!")
                    else Text("Enter name (e.g. Hu Tao)")
                },
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    imeAction = androidx.compose.ui.text.input.ImeAction.Done
                ),
                keyboardActions = androidx.compose.foundation.text.KeyboardActions(
                    onDone = { onKeyboardDone() }
                )
            )
        }
    }
}

@SuppressLint("ContextCastToActivity")
@Composable
private fun FinalScoreDialog(
    score: Int,
    onPlayAgain: () -> Unit
) {
    val activity = (LocalContext.current as Activity)
    AlertDialog(
        onDismissRequest = { },
        title = { Text("Congratulations!") },
        text = { Text("You scored: $score") },
        dismissButton = {
            TextButton(onClick = { activity.finish() }) { Text("Exit") }
        },
        confirmButton = {
            TextButton(onClick = onPlayAgain) { Text("Play Again") }
        }
    )
}