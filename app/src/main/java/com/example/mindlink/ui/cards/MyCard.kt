package com.example.mindlink.ui.cards

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.mindlink.ui.common.ImageUrls
import com.example.mindlink.ui.common.InfoStrings
import com.example.mindlink.ui.text.MyText
import com.example.mindlink.ui.theme.Blue
import com.example.mindlink.ui.theme.CardBG

@Composable
fun MyCard(
    textInfo: String = "",
    image: String = "",
    roundingSize: Dp = 16.dp,
    shadowElevation: Dp = 0.dp,
    onClick: () -> Unit = {},
) {
    val interactionSource = remember { MutableInteractionSource() }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = shadowElevation,
                shape = RoundedCornerShape(roundingSize),
            )
            .clip(RoundedCornerShape(roundingSize))
            .background(
                color = CardBG,
                shape = RoundedCornerShape(roundingSize),
            )
            .padding(vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        MyText(
            text =textInfo,
            textSize = 18.sp,
            modifier = Modifier.padding(8.dp),
            textWeight = FontWeight.SemiBold,
        )
        AsyncImage(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(6.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(
                    color = Color.Transparent,
                    shape = RoundedCornerShape(8.dp)
                ),
            model = image,
            contentDescription = null,
            contentScale = ContentScale.FillWidth,
        )
        MyText(
            modifier = Modifier
                .clickable (onClick = onClick)
                .padding(top = 8.dp, bottom = 2.dp),
            text = "Мои мысли",
            textColor = Blue,
            textSize = 22.sp,
            textWeight = FontWeight.SemiBold,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
@Preview
private fun MyCardPreview() {

    MyCard(
        textInfo = InfoStrings.GRAY_CAT_INFO,
        image = ImageUrls.GRAY_CAT_IMAGE,
    )
}