package com.example.quiztrainer.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quiztrainer.ui.theme.AnimeAccent
import com.example.quiztrainer.ui.theme.AnimeDeepPurple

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
