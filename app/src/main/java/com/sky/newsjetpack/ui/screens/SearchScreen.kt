package com.sky.newsjetpack.ui.screens


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sky.newsjetpack.R
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.ui.navigation.BottomNavScreen
import com.sky.newsjetpack.ui.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = hiltViewModel()
) {
    val searchQuery by viewModel.searchQuery.collectAsState()
    val favourites by viewModel.searchResults.collectAsState()
    Column(
        modifier = Modifier.fillMaxSize()
            .padding(16.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
        ) {
            CircularIcon(
                imageVector = Icons.Default.KeyboardArrowLeft,
                onClick = {navController.popBackStack()}
            )
            Text(
                text = stringResource( id = R.string.search),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier
                    .align(Alignment.Center)
            )

        }
        Spacer(modifier = Modifier.height(18.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            label = { Text("Search News") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(50)
        )


        Spacer(modifier = Modifier.height(16.dp))

        if (favourites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No News found")
            }
        } else {
            LazyColumn {
                items(favourites) { fav ->
                    FavouriteCard(fav) { selectItem ->
                        val route = BottomNavScreen.Detail.createRoute(Article(
                            title = selectItem.title,
                            description = selectItem.description,
                            urlToImage = selectItem.urlToImage,
                            url = selectItem.urlToImage,
                            publishedAt = selectItem.publishedAt,
                            content = selectItem.content
                        ))
                        navController.navigate(route)
                    }
                }
            }
        }

    }
}