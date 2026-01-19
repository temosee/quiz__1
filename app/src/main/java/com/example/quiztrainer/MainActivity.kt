package com.example.quiztrainer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

val AnimeDeepPurple = Color(0xFF120822)
val AnimeMainPurple = Color(0xFF673AB7)
val AnimeAccent = Color(0xFFFF4081)
val CorrectGreen = Color(0xFF00C853)
val WrongRed = Color(0xFFFF1744)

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

class MainActivity : ComponentActivity() {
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

@Composable
fun QuizTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = AnimeMainPurple,
            secondary = AnimeAccent,
            background = AnimeDeepPurple,
            surface = Color(0xFF2D1B4E)
        ),
        typography = Typography(
            displayMedium = TextStyle(
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Black,
                fontSize = 42.sp
            ),
            headlineSmall = TextStyle(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        ),
        content = content
    )
}

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

val quizQuestions = listOf(
    QuizQuestion(
        "Какой аниме-персонаж известен фразой 'Bankai'?",
        listOf("Наруто", "Ичиго Куросаки", "Луффи", "Гоку"),
        1
    ),
    QuizQuestion(
        "Как зовут Девятихвостого демона-лиса в Наруто?",
        listOf("Шукаку", "Мататаби", "Курама", "Гьюки"),
        2
    ),
    QuizQuestion(
        "Сколько секунд есть у владельца Тетради Смерти, чтобы написать причину?",
        listOf("30 секунд", "40 секунд", "60 секунд", "5 секунд"),
        1
    ),
    QuizQuestion(
        "Как называется основное правило алхимии в Fullmetal Alchemist?",
        listOf("Закон Жизни", "Эквивалентный обмен", "Кодекс Истины", "Принцип круга"),
        1
    ),
    QuizQuestion(
        "Кто из этих персонажей является 'Охотником на пиратов'?",
        listOf("Санджи", "Зоро", "Усопп", "Ло"),
        1
    ),
    QuizQuestion(
        "Какую фамилию носит семья наемных убийц в Hunter x Hunter?",
        listOf("Учиха", "Аккерман", "Золдик", "Джостар"),
        2
    ),
    QuizQuestion(
        "Кто был 13-м командиром Разведкорпуса в Attack on Titan?",
        listOf("Леви Аккерман", "Ханджи Зоэ", "Эрвин Смит", "Дот Пиксис"),
        2
    ),
    QuizQuestion(
        "Как называется магическая энергия в мире Hunter x Hunter?",
        listOf("Чакра", "Мана", "Нэн", "Рэйцу"),
        2
    ),
    QuizQuestion(
        "Как называется первый стиль дыхания Танджиро?",
        listOf("Дыхание Огня", "Дыхание Солнца", "Дыхание Воды", "Дыхание Грома"),
        2
    ),
    QuizQuestion(
        "Как называется гигантский био-робот Синдзи в Evangelion?",
        listOf("Ева-00", "Ева-02", "Ева-01", "Гандам"),
        2
    )
)

@Composable
fun StartScreen(onStartClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(AnimeDeepPurple, Color(0xFF000000))))
            .systemBarsPadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Surface(
                color = AnimeAccent.copy(alpha = 0.1f),
                shape = CircleShape,
                modifier = Modifier.size(150.dp).shadow(40.dp, CircleShape),
                border = BorderStroke(2.dp, AnimeAccent)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("⛩️", fontSize = 85.sp)
                }
            }
            
            Spacer(Modifier.height(44.dp))
            
            Text(
                "QUIZ TRAINER",
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Black,
                color = Color.White,
                letterSpacing = 8.sp,
                textAlign = TextAlign.Center,
                fontSize = 44.sp,
                fontFamily = FontFamily.SansSerif
            )
            
            Text(
                "OTAKU EDITION",
                style = MaterialTheme.typography.titleMedium,
                color = AnimeAccent,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 5.sp,
                textAlign = TextAlign.Center,
                fontSize = 18.sp,
                fontStyle = FontStyle.Italic
            )
            
            Spacer(Modifier.height(40.dp))
            
            Text(
                "Докажи свой ранг в мире аниме.\n10 сложных вопросов для истинных фанатов.",
                textAlign = TextAlign.Center,
                color = Color.White.copy(alpha = 0.5f),
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 30.sp,
                fontSize = 17.sp,
                fontFamily = FontFamily.Serif
            )
            
            Spacer(Modifier.height(72.dp))
            
            Button(
                onClick = onStartClick,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(68.dp)
                    .shadow(15.dp, RoundedCornerShape(34.dp)),
                colors = ButtonDefaults.buttonColors(containerColor = AnimeAccent),
                shape = RoundedCornerShape(34.dp)
            ) {
                Text("В ПУТЬ!", fontSize = 20.sp, fontWeight = FontWeight.Black, letterSpacing = 2.sp)
            }
        }
    }
}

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
