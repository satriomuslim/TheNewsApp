package com.main.thenewsapp.presentation.home

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.main.thenewsapp.domain.model.Article
import com.main.thenewsapp.presentation.components.BreakingNewsCard
import com.main.thenewsapp.presentation.components.FeaturedNewsCard
import com.main.thenewsapp.presentation.components.LatestNewsCard
import com.main.thenewsapp.presentation.theme.DarkTeal
import com.main.thenewsapp.presentation.theme.LightGrayBg
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    articles: List<Article>,
    onCategorySelected: (String) -> Unit,
    onFilterClick: () -> Unit,
    onViewMoreClick: () -> Unit,
    onArticleClick: (String) -> Unit
) {
    val viewModel: HomeViewModel = koinViewModel()
    val dynamicCategories by viewModel.categories.collectAsState()
    var selectedCategory by remember { mutableStateOf(dynamicCategories.firstOrNull() ?: "General") }

    LaunchedEffect(dynamicCategories) {
        if (dynamicCategories.isNotEmpty() && selectedCategory == "General") {
            selectedCategory = dynamicCategories.first()
        }
    }

    val featuredArticles = articles.take(3)
    val breakingArticles = articles.drop(3).take(5)
    val latestArticles = articles.drop(8)

    val pagerState = rememberPagerState(pageCount = { featuredArticles.size.coerceAtLeast(1) })

    Scaffold(
        containerColor = Color.White,
        topBar = {
            Column(modifier = Modifier.background(Color.White)) {
                CenterAlignedTopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "oxu", fontWeight = FontWeight.ExtraBold, fontSize = 22.sp, color = DarkTeal)
                            Text(text = ".az", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color.Black)
                        }
                    },
                    actions = {
                        IconButton(onClick = onFilterClick) {
                            Icon(Icons.Default.List, contentDescription = "Explore Sources", tint = Color.Black)
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
                )
                Divider(color = Color(0xFFF0F0F0), thickness = 1.dp)
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                ) {
                    items(dynamicCategories) { category ->
                        val isSelected = category == selectedCategory
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (isSelected) DarkTeal else LightGrayBg)
                                .clickable {
                                    selectedCategory = category
                                    onCategorySelected(category)
                                }
                                .padding(horizontal = 16.dp, vertical = 6.dp),
                        ) {
                            Text(
                                text = category,
                                color = if (isSelected) Color.White else Color.DarkGray,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            if (featuredArticles.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Featured News", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)

                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            repeat(featuredArticles.size) { iteration ->
                                val isCurrent = pagerState.currentPage == iteration
                                Box(
                                    modifier = Modifier
                                        .size(
                                            width = if (isCurrent) 16.dp else 6.dp,
                                            height = 6.dp
                                        )
                                        .clip(CircleShape)
                                    .background(if (isCurrent) DarkTeal else LightGrayBg)
                                )
                            }
                        }
                    }

                    HorizontalPager(
                        state = pagerState,
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        pageSpacing = 12.dp,
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    ) { page ->
                        FeaturedNewsCard(article = featuredArticles[page], onClick = { onArticleClick(featuredArticles[page].url) })
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            if (breakingArticles.isNotEmpty()) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Breaking News", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
                        Text("View More", fontSize = 14.sp, color = Color.Gray, modifier = Modifier.clickable { onViewMoreClick() })
                    }

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(breakingArticles) { article ->
                            BreakingNewsCard(
                                article = article,
                                onClick = { onArticleClick(article.url) })
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                }
            }

            if (latestArticles.isNotEmpty()) {
                item {
                    Text(
                        text = "Latest news",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                }

                items(latestArticles) { article ->
                    LatestNewsCard(article = article, onClick = { onArticleClick(article.url) })
                }
            }
        }
    }
}