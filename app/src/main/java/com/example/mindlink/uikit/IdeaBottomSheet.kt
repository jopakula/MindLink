package com.example.mindlink.uikit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.mindlink.ui.common.IdeaStrings
import com.example.mindlink.ui.common.ImageUrls

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IdeaBottomSheet(
    id: Int = 0,
    image: String? = null,
    onClick: (String) -> Unit = {},
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        modifier = Modifier
            .background(Color.Transparent),
        onDismissRequest = onDismiss,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = IdeaStrings.getIdeaById(id),
                fontSize = 16.sp,
            )
            image?.let {
                AsyncImage(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(500.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            color = Color.Transparent,
                            shape = RoundedCornerShape(8.dp)
                        ),
                    model = image,
                    contentDescription = null,
                    contentScale = ContentScale.FillWidth
                )
            }
        }
    }
}
