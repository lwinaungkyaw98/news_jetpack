package com.sky.newsjetpack.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material.Icon
import androidx.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.state_event.NewsUiEvent
import com.sky.newsjetpack.ui.navigation.BottomNavScreen
import com.sky.newsjetpack.ui.viewmodel.HomeViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val scaffoldState = rememberScaffoldState()
    val uiState = viewModel.uiState

    // Show SnackBar for error messages
    LaunchedEffect(Unit) {
        viewModel.eventFlow.collect { event ->
            when (event) {
                is NewsUiEvent.ShowSnackbar -> {
                    scaffoldState.snackbarHostState.showSnackbar(event.message)
                }

                is NewsUiEvent.NavigateToDetails -> {
                    val route = BottomNavScreen.Detail.createRoute(event.article)
                    navController.navigate(route)
                }

                NewsUiEvent.NavigateToSearch -> {
                    val route = BottomNavScreen.Search.route
                    navController.navigate(route)
                }

                NewsUiEvent.MenuClick -> TODO()

                NewsUiEvent.NavigateToNotification -> {
                    val route = BottomNavScreen.Notification.route
                    navController.navigate(route)
                }
            }
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet (
                modifier = Modifier.width(240.dp)
                    .fillMaxHeight()
            ){
                Text(
                    text = "Menu",
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Divider()

                NavigationDrawerItem(
                    label = { Text("Home") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("home")
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Favourites") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("favourites")
                    }
                )
                NavigationDrawerItem(
                    label = { Text("Settings") },
                    selected = false,
                    onClick = {
                        scope.launch { drawerState.close() }
                        navController.navigate("settings")
                    }
                )
            }
        }
    ){
        Scaffold(
            scaffoldState = scaffoldState
        ) { paddingValues ->
            if (uiState.isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Start: Menu icon
                        CircularIcon(imageVector = Icons.Default.Menu, onClick = {
                            scope.launch { drawerState.open()}
                            })

                        // End: Grouped Search + Notifications
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            CircularIcon(imageVector = Icons.Default.Search,onClick = {
                                viewModel.onSearchClicked()
                            })
                            CircularIcon(imageVector = Icons.Default.Notifications,onClick = {
                                viewModel.onNotificationClicked()
                            })
                        }
                    }
                    Row (modifier = Modifier.fillMaxWidth()
                        .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = "Breaking News",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                    }
                    AutoScrollingCarouselWithIndicator(
                        viewModel,
                        articles = uiState.articles.take(6),
                        modifier = Modifier.padding(paddingValues)
                    )
                    Spacer(Modifier.height(20.dp))

                    Row (modifier = Modifier.fillMaxWidth()
                        .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = "Recommendation",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Text(
                            text = "View all",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = Color.Blue
                        )
                    }

                    RecommendationList(viewModel,articles = uiState.recommends)
                }
            }
        }
    }

}


@Composable
fun AutoScrollingCarouselWithIndicator(
    viewModel: HomeViewModel,
    articles: List<Article>,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()

    val currentIndex by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val visibleItems = layoutInfo.visibleItemsInfo

            val center = layoutInfo.viewportEndOffset / 2
            visibleItems.minByOrNull { item ->
                val itemCenter = (item.offset + item.offset + item.size) / 2
                kotlin.math.abs(itemCenter - center)
            }?.index ?: 0
        }
    }

    if (articles.isEmpty()) return // 🛡️ Early return to prevent crash

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyRow(
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(articles) { article ->
                NewsCarouselCard(item = article,
                    onItemClick = {
                        viewModel.onArticleClicked(article)
                    })
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(top = 4.dp)
        ) {
            articles.forEachIndexed { index, _ ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(
                            width = if (index == currentIndex) 20.dp else 8.dp,
                            height = 8.dp
                        )
                        .clip(RoundedCornerShape(4.dp))
                        .background(
                            if (index == currentIndex) Color.Blue else Color.LightGray
                        )
                )
            }
        }
    }

    LaunchedEffect(Unit) {
        var current = 0
        while (true) {
            delay(1600)
            current = (current + 1) % articles.size
            listState.animateScrollToItem(current)
        }
    }
}


@Composable
fun RecommendationList(
    viewModel: HomeViewModel,
    articles: List<Article>,
){
    val listState = rememberLazyListState()
    LazyColumn(
        state = listState,
    ) {
        items(articles){ article ->
            RecommendCard(
                item = article,
                onClick = { selectedArticle ->
                    viewModel.onArticleClicked(article)
                })
        }
    }
}

@Composable
fun RecommendCard(
    item: Article,
    onClick: (Article) -> Unit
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

@Composable
fun CircularIcon(
    imageVector: ImageVector,
    backgroundColor: Color = Color(0x0C2A2B2C),
    modifier: Modifier = Modifier,
    iconTint: Color = Color.Black,
    size: Dp = 40.dp,
    iconSize: Dp = 24.dp,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(size)
            .background(color = backgroundColor, shape = CircleShape)
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = imageVector,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(iconSize)
        )
    }
}



