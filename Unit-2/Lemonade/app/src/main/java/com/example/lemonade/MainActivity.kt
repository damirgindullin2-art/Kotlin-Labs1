package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LemonadeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LemonApp()
                }
            }
        }
    }
}

@Composable
fun LemonApp() {
    // Текущий шаг (1: дерево, 2: лимон, 3: лимонад, 4: пустой стакан)
    var currentStep by remember { mutableStateOf(1) }

    // Сколько раз нужно нажать на лимон в текущем раунде (от 2 до 4)
    var squeezeCount by remember { mutableStateOf(0) }

    // Выбираем текст и картинку в зависимости от шага
    val textResId = when (currentStep) {
        1 -> R.string.lemon_select
        2 -> R.string.lemon_squeeze
        3 -> R.string.lemon_drink
        else -> R.string.lemon_restart
    }

    val imageResId = when (currentStep) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    val contentDescResId = when (currentStep) {
        1 -> R.string.lemon_tree_content_description
        2 -> R.string.lemon_content_description
        3 -> R.string.lemonade_content_description
        else -> R.string.empty_glass_content_description
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Текст с шагом
        Text(
            text = stringResource(id = textResId),
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Картинка с рамкой и обработкой нажатий
        Image(
            painter = painterResource(id = imageResId),
            contentDescription = stringResource(id = contentDescResId),
            modifier = Modifier
                .wrapContentSize()
                .clickable {
                    when (currentStep) {
                        1 -> {
                            // Нажали на дерево: переходим к лимону, генерируем новое число нажатий
                            currentStep = 2
                            squeezeCount = (2..4).random()
                        }
                        2 -> {
                            // Нажимаем на лимон: уменьшаем счетчик
                            squeezeCount--
                            if (squeezeCount <= 0) {
                                currentStep = 3 // Лимон выжат, переходим к лимонаду
                            }
                        }
                        3 -> currentStep = 4 // Выпили лимонад, остался пустой стакан
                        4 -> currentStep = 1 // Нажали на пустой стакан, начинаем заново
                    }
                }
                .border(
                    width = 2.dp,
                    color = Color(0xFF69CDD8), // RGB (105, 205, 216)
                    shape = RoundedCornerShape(4.dp)
                )
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    LemonadeTheme {
        LemonApp()
    }
}