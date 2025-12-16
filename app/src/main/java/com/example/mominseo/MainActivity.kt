package com.example.mominseo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mominseo.ui.theme.mominseoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            mominseoTheme {
                FoodRandomApp()
            }
        }
    }
}

@Composable
fun FoodRandomApp() {

    val foodList = listOf(
        "보네하우스",
        "청량마라",
        "82덮밥",
        "이삭토스트",
        "학식",
        "그린토마토",
        "매드버거",
        "낮밤",
        "솔반",
        "돈하우스"
    )

    var selectedFood by remember {
        mutableStateOf("우송대 주변음식점🍽️")
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "오늘의 메뉴는?",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = selectedFood,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    selectedFood = foodList.random()
                }
            ) {
                Text("시작")
            }
        }
    }
}
