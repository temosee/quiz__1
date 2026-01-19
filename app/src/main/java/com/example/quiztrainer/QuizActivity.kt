package com.example.quiztrainer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quiztrainer.ui.screens.QuestionScreen
import com.example.quiztrainer.ui.screens.ResultScreen
import com.example.quiztrainer.ui.screens.StartScreen
import com.example.quiztrainer.ui.theme.AnimeDeepPurple
import com.example.quiztrainer.ui.theme.QuizTheme

class QuizActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuizTheme {
                val viewModel: QuizViewModel = viewModel()
                Surface(modifier = Modifier.fillMaxSize(), color = AnimeDeepPurple) {
                    AnimatedContent(
                        targetState = viewModel.uiState.currentScreen,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "screenTransition"
                    ) { screen ->
                        when (screen) {
                            is Screen.Start -> StartScreen(onStartClick = { viewModel.startQuiz() })
                            is Screen.Quiz -> QuestionScreen(
                                uiState = viewModel.uiState,
                                onOptionSelect = { viewModel.selectOption(it) },
                                onNextClick = { viewModel.nextQuestion() }
                            )
                            is Screen.Result -> ResultScreen(
                                uiState = viewModel.uiState,
                                onRestartClick = { viewModel.restart() }
                            )
                        }
                    }
                }
            }
        }
    }
}
