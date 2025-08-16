package com.sky.newsjetpack.ui.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.SnackbarHost
import androidx.compose.material.SnackbarHostState
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.ui.viewmodel.DetailViewModel

@Composable
@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
fun DetailScreen(
    article: Article,
    onBackClick: () -> Unit,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val screenHeight = LocalConfiguration.current.screenHeightDp.dp
    val snackbarHostState = remember { SnackbarHostState() }
    val isFav by viewModel.isFavourite(article.title).collectAsState()


    // Collect snackbar messages
    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ){  paddingValues ->
        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
            val (imageRef, titleRef, descriptionRef, backButtonRef,favouriteRef,spacer) = createRefs()

            // Image - takes half screen height
            Image(
                painter = rememberAsyncImagePainter(model = article.urlToImage),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(screenHeight / 2)
                    .constrainAs(imageRef) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    }
            )

            Spacer(modifier = Modifier.height(30.dp).constrainAs(spacer){
                bottom.linkTo(imageRef.bottom)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            })

            // Title - aligned to bottom of image
            Text(
                text = article.title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.h6,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .constrainAs(titleRef) {
                        bottom.linkTo(descriptionRef.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        width = Dimension.fillToConstraints
                    }
            )



            // Description - below the title
            Text(
                text = article.description?:"",
                style = MaterialTheme.typography.body2,
                modifier = Modifier
                    .clip(RoundedCornerShape(topEnd = 30.dp, topStart = 30.dp))
                    .background(color = Color.White)
                    .padding(16.dp)
                    .constrainAs(descriptionRef) {
                        top.linkTo(spacer.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                        width = Dimension.fillToConstraints
                        height = Dimension.fillToConstraints
                    }

            )

            CircularIcon(
                imageVector = Icons.Default.KeyboardArrowLeft,
                backgroundColor = Color.Black.copy(0.8f),
                onClick = {onBackClick()},
                modifier = Modifier
                    .padding(16.dp)
                    .size(36.dp)
                    .clickable { onBackClick() }
                    .constrainAs(backButtonRef) {
                        top.linkTo(imageRef.top)
                        start.linkTo(imageRef.start)
                    },
                iconTint = Color.White,
                iconSize = 28.dp,
            )
            CircularIcon(
                imageVector = if(isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                backgroundColor = Color.Black.copy(0.8f),
                onClick = {
                    if(isFav){
                        viewModel.removeFavourite(article.title)
                    }else {
                        viewModel.addFavourite(article)
                    }
                },
                modifier = Modifier
                    .padding(16.dp)
                    .size(36.dp)
                    .clickable { onBackClick() }
                    .constrainAs(favouriteRef) {
                        top.linkTo(imageRef.top)
                        end.linkTo(imageRef.end)
                    },
                iconTint = Color.White,
                iconSize = 28.dp,
            )
        }
    }


}
