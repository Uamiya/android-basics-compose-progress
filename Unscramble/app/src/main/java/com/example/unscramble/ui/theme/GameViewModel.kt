package com.example.unscramble.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.unscramble.data.MAX_NO_OF_CHARACTERS
import com.example.unscramble.data.SCORE_INCREASE
import com.example.unscramble.data.allCharacters
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class GameUiState(
    val currentImageRes: Int = 0, // <--- Вместо текста теперь ID картинки
    val isGuessedWordWrong: Boolean = false,
    val score: Int = 0,
    val currentWordCount: Int = 1,
    val isGameOver: Boolean = false
)

class GameViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(GameUiState())
    val uiState: StateFlow<GameUiState> = _uiState.asStateFlow()

    // Храним правильный ответ текущего персонажа
    private var currentCharacterName: String = ""
    private var usedCharacters = mutableSetOf<Int>() // Используем ID картинок, чтобы не повторялись

    var userGuess by mutableStateOf("")
        private set

    init {
        resetGame()
    }

    fun updateUserGuess(guessedWord: String) {
        userGuess = guessedWord
    }

    fun checkUserGuess() {
        // Сравниваем ввод пользователя с правильным именем (без учета регистра)
        if (userGuess.equals(currentCharacterName, ignoreCase = true)) {
            val updatedScore = _uiState.value.score.plus(SCORE_INCREASE)
            updateGameState(updatedScore)
        } else {
            _uiState.update { currentState ->
                currentState.copy(isGuessedWordWrong = true)
            }
        }
        updateUserGuess("")
    }

    fun skipWord() {
        updateGameState(_uiState.value.score)
        updateUserGuess("")
    }

    fun resetGame() {
        usedCharacters.clear()
        _uiState.value = GameUiState(currentImageRes = pickRandomCharacter())
    }

    private fun updateGameState(updatedScore: Int) {
        if (usedCharacters.size == MAX_NO_OF_CHARACTERS) {
            _uiState.update { currentState ->
                currentState.copy(
                    isGuessedWordWrong = false,
                    score = updatedScore,
                    isGameOver = true
                )
            }
        } else {
            _uiState.update { currentState ->
                currentState.copy(
                    isGuessedWordWrong = false,
                    currentImageRes = pickRandomCharacter(), // Берем новую картинку
                    currentWordCount = currentState.currentWordCount.inc(),
                    score = updatedScore
                )
            }
        }
    }

    // Логика выбора случайного персонажа (без перемешивания букв)
    private fun pickRandomCharacter(): Int {
        val randomCharacter = allCharacters.random()
        return if (usedCharacters.contains(randomCharacter.imageRes)) {
            pickRandomCharacter()
        } else {
            usedCharacters.add(randomCharacter.imageRes)
            currentCharacterName = randomCharacter.name // Запоминаем правильный ответ
            randomCharacter.imageRes
        }
    }
}