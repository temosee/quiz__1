package com.example.quiztrainer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.quiztrainer.data.quizQuestions


sealed class Screen {
    object Start : Screen()
    object Quiz : Screen()
    object Result : Screen()
}

data class QuizUiState(
    val currentScreen: Screen = Screen.Start,
    val currentQuestionIndex: Int = 0,
    val userAnswers: List<Int?> = emptyList(),
    val score: Int = 0,
    val isAnswered: Boolean = false
)

class QuizViewModel : ViewModel() {
    var uiState by mutableStateOf(QuizUiState())
        private set

    fun startQuiz() {
        uiState = QuizUiState(
            currentScreen = Screen.Quiz,
            userAnswers = List(quizQuestions.size) { null }
        )
    }

    fun selectOption(index: Int) {
        if (uiState.isAnswered) return

        val newList = uiState.userAnswers.toMutableList()
        newList[uiState.currentQuestionIndex] = index
        uiState = uiState.copy(userAnswers = newList, isAnswered = true)
    }

    fun nextQuestion() {
        val isCorrect = uiState.userAnswers[uiState.currentQuestionIndex] == quizQuestions[uiState.currentQuestionIndex].correctIndex
        val newScore = if (isCorrect) uiState.score + 1 else uiState.score

        if (uiState.currentQuestionIndex < quizQuestions.size - 1) {
            uiState = uiState.copy(
                currentQuestionIndex = uiState.currentQuestionIndex + 1,
                score = newScore,
                isAnswered = false
            )
        } else {
            uiState = uiState.copy(
                currentScreen = Screen.Result,
                score = newScore
            )
        }
    }

    fun restart() {
        uiState = QuizUiState()
    }
}
