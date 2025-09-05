package com.example.mindlink.ui.screens.lesons

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Button
import androidx.compose.material3.CardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.mindlink.ui.cards.MyCard
import com.example.mindlink.ui.common.ImageUrls
import com.example.mindlink.ui.common.InfoStrings
import com.example.mindlink.ui.text.MyText
import com.example.mindlink.ui.theme.Blue
import com.example.mindlink.ui.theme.CardBG
import com.example.mindlink.ui.theme.TextWhite
import com.example.mindlink.ui.theme.TitleGradientBottom
import com.example.mindlink.ui.theme.TitleGradientTop
import com.example.mindlink.uikit.IdeaBottomSheet

@Composable
fun Lesson1Screen(
    navigationController: NavController,
    param: String = " "
) {

    var showBottomSheet by rememberSaveable { mutableStateOf(false) }
    var selectedId by rememberSaveable { mutableIntStateOf(0) }
    var image by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
            .shadow(
                shape = RoundedCornerShape(8.dp),
                elevation = 8.dp,
            )
            .background(
                color = Color.White,
                shape = RoundedCornerShape(16.dp)
            )
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Row(
            modifier = Modifier
                .shadow(
                    elevation = 2.dp,
                    shape = RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp)
                )
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(listOf(TitleGradientTop, TitleGradientBottom)),
                ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Icon(
                modifier = Modifier
                    .size(40.dp),
                imageVector = Icons.Rounded.Menu,
                contentDescription = null,
                tint = CardBG
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                MyText(
                    modifier = Modifier
                        .padding(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 2.dp),
                    text = InfoStrings.LESSON_1_TITLE,
                    textWeight = FontWeight.Bold,
                    textSize = 34.sp,
                    textColor = CardBG
                )
                MyText(
                    modifier = Modifier
                        .padding(bottom = 2.dp),
                    text = InfoStrings.LESSON_1_NAME,
                    textWeight = FontWeight.SemiBold,
                    textSize = 28.sp,
                    textColor = CardBG
                )
            }
            Icon(
                modifier = Modifier
                    .size(40.dp),
                imageVector = Icons.Rounded.Person,
                contentDescription = null,
                tint = CardBG,
            )
        }
        LazyColumn(
            modifier = Modifier.padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item{
                MyCard(
                    textInfo = InfoStrings.GRAY_CAT_INFO,
                    image = ImageUrls.GRAY_CAT_IMAGE,
                    onClick = {
                        selectedId = 1
                        image = ImageUrls.GRAY_CAT_IMAGE
                        showBottomSheet = true
                    }
                )
            }
            item{
                MyCard(
                    textInfo = InfoStrings.GINGER_CAT_INFO,
                    image = ImageUrls.GINGER_CAT_IMAGE,
                    onClick = {
                        selectedId = 2
                        image = ImageUrls.GINGER_CAT_IMAGE
                        showBottomSheet = true
                    }
                )
            }
            item{
                MyCard(
                    textInfo = InfoStrings.WHITE_CAT_INFO,
                    image = ImageUrls.WHITE_CAT_IMAGE,
                    onClick = {
                        selectedId = 3
                        image = ImageUrls.WHITE_CAT_IMAGE
                        showBottomSheet = true
                    }
                )
            }
            item{
                MyCard(
                    textInfo = InfoStrings.BLACK_CAT_INFO,
                    image = ImageUrls.BLACK_CAT_IMAGE,
                    onClick = {
                        selectedId = 4
                        image = ImageUrls.BLACK_CAT_IMAGE_MIND
                        showBottomSheet = true
                    }
                )
            }
            item{
                Button(
                    onClick = {
                        navigationController.popBackStack()
                    }
                ) {
                    MyText(
                        text = "Вернуться к урокам",
                        textColor = TextWhite)
                }
            }


        }
        if (showBottomSheet) {
            IdeaBottomSheet(
                id = selectedId,
                image = image ,
                onDismiss = { showBottomSheet = false }
            )
        }

    }
}

@Composable
@Preview(
    showBackground = true,
    backgroundColor = 0xFFFFFFFF
)
private fun Lesson1ScreenPreview() {
    Lesson1Screen(navigationController = rememberNavController())
}