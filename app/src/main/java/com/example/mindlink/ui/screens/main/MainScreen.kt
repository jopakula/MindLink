package com.example.mindlink.ui.screens.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.mindlink.ui.navigation.Screens
import com.example.mindlink.ui.text.MyText
import com.example.mindlink.ui.theme.TextWhite
import com.example.mindlink.ui.theme.TitleGradientBottom
import com.example.mindlink.ui.theme.TitleGradientTop
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MainScreen(
    navigationController: NavController,
){
val context = LocalContext.current
    Column(
        modifier = Modifier
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(8.dp)
            )
        .fillMaxSize()
        .padding(8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(listOf(TitleGradientTop, TitleGradientBottom)),
                    shape = RoundedCornerShape(8.dp)
                )
            ,
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Button(
                    modifier = Modifier.shadow(
                        elevation = 16.dp,
                        shape = RoundedCornerShape(16.dp)),
                    onClick = {
                        CoroutineScope(Dispatchers.Main).launch {
                            delay(500)
                            navigationController.navigate(Screens.Lesson1.screen)
                        }
                    }
                ) {
                    MyText(
                        text = "Урок # 1",
                        textColor = TextWhite,
                    )
                }
                Button(
                    onClick = {},
                    enabled = false,
                ) {
                    MyText(
                        text = "Урок # 2",
                    )
                }
                Button(
                    onClick = {},
                    enabled = false,
                ) {
                    MyText(
                        text = "Урок # 3",
                    )
                }
                Button(
                    onClick = {},
                    enabled = false,
                ) {
                    MyText(
                        text = "Урок # 4",
                    )
                }
                Button(
                    onClick = {},
                    enabled = false,
                ) {
                    MyText(
                        text = "Урок # 5",
                    )
                }
            }
        }
    }
}

@Composable
@Preview(
    showBackground = true,
    backgroundColor = 0xFFFFFFFF
)
private fun MainScreenPreview(){
    MainScreen(navigationController = rememberNavController())
}
