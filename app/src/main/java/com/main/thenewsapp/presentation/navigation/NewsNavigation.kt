package com.main.thenewsapp.presentation.navigation

import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.main.thenewsapp.presentation.home.HomeScreen
import com.main.thenewsapp.presentation.home.HomeViewModel
import com.main.thenewsapp.presentation.source.SourceScreen
import com.main.thenewsapp.presentation.article.ArticleScreen
import com.main.thenewsapp.presentation.components.ArticleWebView
import org.koin.androidx.compose.koinViewModel
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NewsNavigation() {
    val navController = rememberNavController()

    SharedTransitionLayout {
        NavHost(navController = navController, startDestination = "home") {

            composable("home") {
                val homeViewModel: HomeViewModel = koinViewModel()
                val articles by homeViewModel.articles.collectAsState()

                HomeScreen(
                    articles = articles,
                    onCategorySelected = { category ->
                        homeViewModel.fetchArticlesByCategory(category)
                    },
                    onFilterClick = {
                        navController.navigate("sources/General")
                    },
                    onViewMoreClick = {
                        navController.navigate("articles/nbc-news/Breaking News")
                    },
                    onArticleClick = { url ->
                        val encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8.toString())
                        navController.navigate("webview/$encodedUrl")
                    }
                )
            }

            composable("sources/{category}") { backStackEntry ->
                val category = backStackEntry.arguments?.getString("category") ?: "General"

                SourceScreen(
                    category = category,
                    onBackClick = { navController.popBackStack() },
                    onSourceClick = { sourceId, sourceName ->
                        navController.navigate("articles/$sourceId/$sourceName")
                    }
                )
            }

            composable("articles/{sourceId}/{sourceName}") { backStackEntry ->
                val sourceId = backStackEntry.arguments?.getString("sourceId") ?: ""
                val sourceName = backStackEntry.arguments?.getString("sourceName") ?: "Articles"

                ArticleScreen(
                    sourceId = sourceId,
                    sourceName = sourceName,
                    sharedTransitionScope = this@SharedTransitionLayout,
                    animatedVisibilityScope = this@composable,
                    onBackClick = { navController.popBackStack() },
                    onArticleClick = { url ->
                        val encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8.toString())
                        navController.navigate("webview/$encodedUrl")
                    }
                )
            }

            composable(
                route = "webview/{url}",
                arguments = listOf(navArgument("url") { type = NavType.StringType })
            ) { backStackEntry ->
                val url = backStackEntry.arguments?.getString("url") ?: ""
                ArticleWebView(
                    url = URLDecoder.decode(url, StandardCharsets.UTF_8.toString()),
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}