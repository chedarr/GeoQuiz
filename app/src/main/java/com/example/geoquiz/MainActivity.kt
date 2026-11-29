package com.example.geoquiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.geoquiz.ui.theme.GeoQuizTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeoQuizTheme {
                GeoQuizScreen()
            }
        }
    }
}

data class QuizQuestion(
    val text: String,
    val correctAnswer: Boolean
)

@Composable
fun GeoQuizScreen(modifier: Modifier = Modifier){

    val questions = listOf(
        QuizQuestion(
            "Canberra is the capital of Australia.",
            true
        ),
        QuizQuestion(
            "The Pacific Ocean is larger than the Atlantic Ocean.",
            true
        ),
        QuizQuestion(
            "The Suez Canal connects the Red Sea and the Indian Ocean.",
            false
        ),
        QuizQuestion(
            "The source of the Nile River is in Egypt.",
            false
        ),
        QuizQuestion(
            "The Amazon River is the longest river in the Americas.",
            true
        ),
        QuizQuestion(
            "Lake Baikal is the world's oldest and deepest freshwater lake.",
            true
        )
    )


    val currentQuestionIndex = remember {
        mutableIntStateOf(0)
    }

    //количество правильных ответов
    val score = remember{
        mutableIntStateOf(0)
    }

    val isAnswered = remember {
        mutableStateOf(false)
    }

    val isLastQuestionAnswered =
        currentQuestionIndex.intValue == questions.lastIndex && isAnswered.value


    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color.White
    ){
        Column(
            modifier = Modifier.fillMaxSize()
                .background(Color.White)

        ){
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.primary)
                    .padding(horizontal = 24.dp, vertical = 22.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text(
                    text = "GeoQuiz",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = questions[currentQuestionIndex.intValue].text,
                    modifier = Modifier.offset(y = (-80).dp),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(40.dp))

                Text(
                    text = "Счёт: ${score.intValue} | Ответ дан: ${isAnswered.value}",
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(40.dp))

                if (!isAnswered.value) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Button(
                            onClick = {
                                if (!isAnswered.value){
                                    if (questions[currentQuestionIndex.intValue].correctAnswer){
                                        score.intValue++
                                    }
                                    isAnswered.value = true
                                }
                            },

                            modifier = Modifier.weight(1f),
                        ) {
                            Text(
                                text = "True",
                                fontSize = 18.sp
                            )
                        }

                        Button(
                            onClick = {
                                if (!isAnswered.value){
                                    if (!questions[currentQuestionIndex.intValue].correctAnswer){
                                        score.intValue++
                                    }
                                    isAnswered.value = true
                                }
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = "False",
                                fontSize = 18.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                if (!isLastQuestionAnswered){
                    Button(
                        onClick = {
                            if (currentQuestionIndex.intValue < questions.lastIndex) {
                                currentQuestionIndex.intValue++
                                isAnswered.value = false
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Next ->",
                            fontSize = 18.sp
                        )

                    }
                }
                
            }

        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GeoQuizTheme {
        GeoQuizScreen()
    }
}