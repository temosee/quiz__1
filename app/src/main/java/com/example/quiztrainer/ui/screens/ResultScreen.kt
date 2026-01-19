package com.example.quiztrainer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiztrainer.QuizUiState
import com.example.quiztrainer.data.quizQuestions
import com.example.quiztrainer.ui.theme.AnimeAccent
import com.example.quiztrainer.ui.theme.AnimeDeepPurple
import com.example.quiztrainer.ui.theme.AnimeMainPurple
import com.example.quiztrainer.ui.theme.CorrectGreen
import com.example.quiztrainer.ui.theme.WrongRed

@Composable
fun ResultScreen(uiState: QuizUiState, onRestartClick: () -> Unit) {
    var showDetails by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(AnimeDeepPurple)
            .systemBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 56.dp, start = 32.dp, end = 32.dp, bottom = 32.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .background(Brush.verticalGradient(listOf(AnimeMainPurple, Color(0xFF311B92)))),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "МИССИЯ ВЫПОЛНЕНА", 
                    color = Color.White.copy(alpha = 0.6f), 
                    fontWeight = FontWeight.Black, 
                    letterSpacing = 4.sp,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(Modifier.height(8.dp))
                
                val percentage = (uiState.score * 100) / quizQuestions.size
                
                Text(
                    "${uiState.score} / ${quizQuestions.size}",
                    style = MaterialTheme.typography.displayLarge,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    fontSize = 76.sp,
                    fontFamily = FontFamily.SansSerif
                )
                
                Text(
                    "$percentage%",
                    color = Color.White.copy(alpha = 0.8f),
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.SansSerif
                )
                
                Spacer(Modifier.height(16.dp))
                
                val (rank, color) = when {
                    percentage >= 90 -> "S-РАНГ: МАСТЕР" to Color(0xFFFFD700)
                    percentage >= 70 -> "A-РАНГ: ЭЛИТА" to Color(0xFFC0C0C0)
                    percentage >= 50 -> "B-РАНГ: ВОИН" to Color(0xFFCD7F32)
                    else -> "C-РАНГ: НОВИЧОК" to Color.White
                }
                
                Surface(
                    color = color.copy(alpha = 0.2f),
                    shape = CircleShape,
                    border = BorderStroke(2.dp, color)
                ) {
                    Text(
                        rank,
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
                        color = color,
                        fontWeight = FontWeight.Black,
                        fontSize = 15.sp,
                        letterSpacing = 2.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                }
            }
        }

        if (!showDetails) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 40.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "ВЕЛИКОЛЕПНО!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                    letterSpacing = 4.sp,
                    fontSize = 28.sp,
                    fontFamily = FontFamily.SansSerif
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    "Ты прошел это испытание.\nПроверь отчет о битве или\nначни новую миссию.",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.4f),
                    lineHeight = 28.sp,
                    fontSize = 17.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic
                )
                
                Spacer(Modifier.weight(1f))
                
                Button(
                    onClick = { showDetails = true },
                    modifier = Modifier.fillMaxWidth().height(64.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.05f)),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                ) {
                    Text("ОТЧЕТ О БИТВЕ", color = Color.White, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                }
                
                Spacer(Modifier.height(18.dp))
                
                Button(
                    onClick = onRestartClick,
                    modifier = Modifier.fillMaxWidth().height(64.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AnimeAccent)
                ) {
                    Icon(Icons.Default.Refresh, null, modifier = Modifier.size(20.dp))
                    Spacer(Modifier.width(10.dp))
                    Text("ПОВТОРИТЬ МИССИЮ", fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                }
                Spacer(Modifier.height(48.dp))
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 48.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        "ЖУРНАЛ МИССИИ",
                        color = AnimeAccent,
                        fontWeight = FontWeight.Black,
                        fontSize = 22.sp,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                        textAlign = TextAlign.Center,
                        letterSpacing = 4.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
                
                itemsIndexed(quizQuestions) { index, q ->
                    val userAns = uiState.userAnswers[index]
                    val isCorrect = userAns == q.correctIndex
                    
                    Card(
                        modifier = Modifier.fillMaxWidth().shadow(10.dp, RoundedCornerShape(22.dp)),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.04f)),
                        border = BorderStroke(1.dp, if (isCorrect) CorrectGreen.copy(alpha = 0.4f) else WrongRed.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(24.dp)) {
                            Row(verticalAlignment = Alignment.Top) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(if (isCorrect) CorrectGreen else WrongRed, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("${index + 1}", color = Color.White, fontWeight = FontWeight.Black, fontSize = 15.sp)
                                }
                                Spacer(Modifier.width(18.dp))
                                Text(
                                    q.question,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyLarge,
                                    fontSize = 18.sp,
                                    lineHeight = 26.sp,
                                    fontFamily = FontFamily.Serif
                                )
                            }
                            Spacer(Modifier.height(20.dp))
                            Column(modifier = Modifier.padding(start = 52.dp)) {
                                Text(
                                    "Твой ответ: ${if (userAns != null) q.options[userAns] else "---"}",
                                    color = if (isCorrect) CorrectGreen else WrongRed,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontFamily = FontFamily.SansSerif
                                )
                                if (!isCorrect) {
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        "Верно: ${q.options[q.correctIndex]}",
                                        color = CorrectGreen,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Black,
                                        fontFamily = FontFamily.SansSerif
                                    )
                                }
                            }
                        }
                    }
                }
                
                item {
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = onRestartClick,
                        modifier = Modifier.fillMaxWidth().height(68.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AnimeAccent)
                    ) {
                        Text("В ГЛАВНОЕ МЕНЮ", fontWeight = FontWeight.Black, letterSpacing = 2.sp)
                    }
                    Spacer(Modifier.height(48.dp))
                }
            }
        }
    }
}
