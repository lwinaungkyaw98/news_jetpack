package com.sky.newsjetpack.ui.screens

import android.widget.Space
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.data.local.entity.FavouriteEntity
import com.sky.newsjetpack.ui.navigation.BottomNavScreen
import com.sky.newsjetpack.ui.viewmodel.FavouriteVideModel

@Composable
fun BookMarkScreen(
    navController: NavController,
    viewModel: FavouriteVideModel = hiltViewModel()
) {
    val favourites by viewModel.favourites.collectAsState()

    if (favourites.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No favourites yet"
            )
        }
    } else {
        val listState = rememberLazyListState()
        LazyColumn(
            state = listState,
        ) {
            item {
                Column {
                    Box(
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Favourites List",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }

            }
            items(favourites){ fav ->
                FavouriteCard(
                    item = fav,
                    onClick = { selectedArticle ->
                        val route = BottomNavScreen.Detail.createRoute(Article(
                            selectedArticle.title,
                            selectedArticle.description,
                            selectedArticle.urlToImage,
                            selectedArticle.urlToImage,
                            selectedArticle.publishedAt,
                            content = selectedArticle.content,
                        ))
                        navController.navigate(route)
                    })
            }
        }
    }
}

@Composable
fun FavouriteCard(
    item: FavouriteEntity,
    onClick: (FavouriteEntity) -> Unit
){
    Row (
        modifier = Modifier.fillMaxWidth()
            .clickable { onClick(item) }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ){
        AsyncImage(
            model = item.urlToImage,
            contentDescription = "Card Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier.width(120.dp)
                .height(100.dp)
                .padding(end = 12.dp)
                .clip(RoundedCornerShape(20.dp))
        )
        Column (
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = item.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.W500,
                color = Color.Black
            )

            Text(
                text = item.publishedAt,
                fontSize = 10.sp,
                fontWeight = FontWeight.Normal,
                color = Color.Gray
            )

        }
    }
}