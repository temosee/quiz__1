package com.example.quiztrainer.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiztrainer.QuizUiState
import com.example.quiztrainer.data.quizQuestions
import com.example.quiztrainer.ui.theme.AnimeAccent
import com.example.quiztrainer.ui.theme.AnimeDeepPurple
import com.example.quiztrainer.ui.theme.CorrectGreen
import com.example.quiztrainer.ui.theme.WrongRed

@Composable
fun QuestionScreen(
    uiState: QuizUiState,
    onOptionSelect: (Int) -> Unit,
    onNextClick: () -> Unit
) {
    val questionIndex = uiState.currentQuestionIndex
    val selectedOptionIndex = uiState.userAnswers.getOrNull(questionIndex)
    val question = quizQuestions[questionIndex]
    val progress by animateFloatAsState(targetValue = (questionIndex + 1).toFloat() / quizQuestions.size, label = "progress")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AnimeDeepPurple)
            .padding(horizontal = 24.dp)
            .systemBarsPadding()
    ) {
        Spacer(Modifier.height(24.dp))
        
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(16.dp).clip(CircleShape),
            color = AnimeAccent,
            trackColor = Color.White.copy(alpha = 0.05f)
        )

        Spacer(Modifier.height(40.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(
                "ЭТАП ${questionIndex + 1}", 
                color = AnimeAccent.copy(alpha = 0.7f), 
                fontWeight = FontWeight.Black, 
                fontSize = 14.sp, 
                letterSpacing = 2.sp,
                fontFamily = FontFamily.Monospace
            )
            Text(
                "${questionIndex + 1} / ${quizQuestions.size}", 
                color = Color.White, 
                fontWeight = FontWeight.ExtraBold, 
                fontSize = 16.sp
            )
        }
        
        Spacer(Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth().shadow(25.dp, RoundedCornerShape(30.dp)),
            shape = RoundedCornerShape(30.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF211438)),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
        ) {
            Text(
                question.question,
                modifier = Modifier.padding(36.dp).fillMaxWidth(),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                lineHeight = 38.sp,
                fontSize = 24.sp,
                fontFamily = FontFamily.Serif
            )
        }

        Spacer(Modifier.height(48.dp))

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(18.dp)) {
            question.options.forEachIndexed { index, option ->
                val isCorrect = index == question.correctIndex
                val isSelected = index == selectedOptionIndex
                
                val surfaceColor by animateColorAsState(
                    targetValue = when {
                        !uiState.isAnswered -> Color.White.copy(alpha = 0.05f)
                        isCorrect -> CorrectGreen
                        isSelected -> WrongRed
                        else -> Color.White.copy(alpha = 0.02f)
                    },
                    label = "optionColor"
                )

                Surface(
                    onClick = { onOptionSelect(index) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = surfaceColor,
                    border = BorderStroke(1.dp, if (uiState.isAnswered && (isCorrect || isSelected)) Color.Transparent else Color.White.copy(alpha = 0.08f))
                ) {
                    Row(modifier = Modifier.padding(24.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = option,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyLarge,
                            color = if (uiState.isAnswered && (isCorrect || isSelected)) Color.White else Color.White.copy(alpha = 0.9f),
                            fontWeight = if (uiState.isAnswered && isCorrect) FontWeight.Black else FontWeight.Bold,
                            fontSize = 18.sp,
                            fontFamily = FontFamily.SansSerif
                        )
                        if (uiState.isAnswered) {
                            Icon(
                                imageVector = if (isCorrect) Icons.Default.CheckCircle else Icons.Default.Close,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }
            }
        }

        Button(
            onClick = onNextClick,
            enabled = uiState.isAnswered,
            modifier = Modifier.fillMaxWidth().height(72.dp).padding(vertical = 4.dp),
            shape = RoundedCornerShape(36.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AnimeAccent)
        ) {
            Text("СЛЕДУЮЩИЙ ЭТАП", fontWeight = FontWeight.Black, letterSpacing = 3.sp, fontSize = 16.sp, fontFamily = FontFamily.SansSerif)
        }
        Spacer(Modifier.height(24.dp))
    }
}
