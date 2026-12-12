package com.example.unscramble.ui



import com.example.unscramble.data.MAX_NO_OF_CHARACTERS
import com.example.unscramble.data.SCORE_INCREASE
import com.example.unscramble.data.allCharacters
import com.example.unscramble.ui.theme.GameViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GameViewModelTest {
    // Для каждого теста JUnit создаст НОВЫЙ экземпляр этой переменной.
    // Поэтому тесты не влияют друг на друга.
    private val viewModel = GameViewModel()

    // Хитрый помощник: по ID картинки находит правильное имя персонажа
    private fun getCorrectName(imageResId: Int): String {
        return allCharacters.find { it.imageRes == imageResId }?.name ?: ""
    }

    // 1. SUCCESS PATH (Успешный сценарий: угадали имя)
    @Test
    fun gameViewModel_CorrectCharacterGuessed_ScoreUpdatedAndErrorFlagUnset() {
        var currentGameUiState = viewModel.uiState.value
        // Узнаем правильное имя текущего персонажа
        val correctName = getCorrectName(currentGameUiState.currentImageRes)

        // Вводим правильное имя и проверяем
        viewModel.updateUserGuess(correctName)
        viewModel.checkUserGuess()

        currentGameUiState = viewModel.uiState.value
        // Проверяем, что ошибки нет
        assertFalse(currentGameUiState.isGuessedWordWrong)
        // Проверяем, что счет увеличился на 20
        assertEquals(SCORE_INCREASE, currentGameUiState.score)
    }

    // 2. ERROR PATH (Ошибочный сценарий: ввели ерунду)
    @Test
    fun gameViewModel_IncorrectGuess_ErrorFlagSet() {
        val incorrectName = "Paimon" // (или любое имя, которого нет в списке)

        viewModel.updateUserGuess(incorrectName)
        viewModel.checkUserGuess()

        val currentGameUiState = viewModel.uiState.value
        // Счет должен остаться 0
        assertEquals(0, currentGameUiState.score)
        // Должен включиться флаг ошибки (текстовое поле покраснеет)
        assertTrue(currentGameUiState.isGuessedWordWrong)
    }

    // 3. BOUNDARY CASE (Граничный случай: старт игры)
    @Test
    fun gameViewModel_Initialization_FirstCharacterLoaded() {
        val gameUiState = viewModel.uiState.value

        // При старте счет 0, номер персонажа 1, игра не окончена, ошибок нет
        assertEquals(0, gameUiState.score)
        assertEquals(1, gameUiState.currentWordCount)
        assertFalse(gameUiState.isGuessedWordWrong)
        assertFalse(gameUiState.isGameOver)
    }

    // 4. BOUNDARY CASE (Граничный случай: игра пройдена до конца)
    @Test
    fun gameViewModel_AllCharactersGuessed_UiStateUpdatedCorrectly() {
        var expectedScore = 0
        var currentGameUiState = viewModel.uiState.value
        var correctName = getCorrectName(currentGameUiState.currentImageRes)

        // Симулируем, что игрок угадал 10 раз подряд
        repeat(MAX_NO_OF_CHARACTERS) {
            expectedScore += SCORE_INCREASE
            viewModel.updateUserGuess(correctName)
            viewModel.checkUserGuess()

            currentGameUiState = viewModel.uiState.value
            correctName = getCorrectName(currentGameUiState.currentImageRes)

            assertEquals(expectedScore, currentGameUiState.score)
        }

        // После 10-го раза игра должна завершиться
        assertEquals(MAX_NO_OF_CHARACTERS, currentGameUiState.currentWordCount)
        assertTrue(currentGameUiState.isGameOver)
    }

    // 5. SKIP WORD (Пропуск персонажа - для 100% покрытия кода)
    @Test
    fun gameViewModel_CharacterSkipped_ScoreUnchangedAndWordCountIncreased() {
        var currentGameUiState = viewModel.uiState.value
        val correctName = getCorrectName(currentGameUiState.currentImageRes)

        // Сначала угадываем одного, чтобы счет стал 20
        viewModel.updateUserGuess(correctName)
        viewModel.checkUserGuess()

        currentGameUiState = viewModel.uiState.value
        val lastWordCount = currentGameUiState.currentWordCount

        // Теперь нажимаем Skip
        viewModel.skipWord()
        currentGameUiState = viewModel.uiState.value

        // Счет не изменился (остался 20), но счетчик персонажей вырос
        assertEquals(SCORE_INCREASE, currentGameUiState.score)
        assertEquals(lastWordCount + 1, currentGameUiState.currentWordCount)
    }
}