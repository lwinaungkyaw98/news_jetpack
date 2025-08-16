package com.sky.newsjetpack.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.sky.newsjetpack.R
import com.sky.newsjetpack.data.Article

@Composable
fun NewsCarouselCard(
    item: Article,
    onItemClick: (Article) -> Unit
) {
    Box(
        modifier = Modifier
            .width(340.dp)
            .height(200.dp)
            .padding(8.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable { onItemClick(item) }
    ) {
        AsyncImage(
            model =
                ImageRequest.Builder(LocalContext.current)
                    .data(item.urlToImage)
                    .crossfade(true)
                    .build(),
            placeholder = painterResource(R.drawable.ic_launcher_foreground),
            error = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Card Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .height(50.dp) // height of the gradient overlay
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.8f) // Adjust opacity as needed
                        )
                    )
                )
        )

        Text(
            text = item.title,
            color = Color.White,
            fontSize = 14.sp,
            maxLines = 2,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.fillMaxWidth()
                .align(Alignment.BottomStart)
                .padding(12.dp)
        )
    }
}

