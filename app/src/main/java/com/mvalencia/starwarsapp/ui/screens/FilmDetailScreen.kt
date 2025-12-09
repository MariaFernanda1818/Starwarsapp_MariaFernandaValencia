package com.mvalencia.starwarsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.ui.FilmDetailViewModel
import com.mvalencia.starwarsapp.ui.components.BaseScreen
import com.mvalencia.starwarsapp.ui.components.FilmHeaderCard
import com.mvalencia.starwarsapp.ui.theme.StarAccent
import com.mvalencia.starwarsapp.ui.theme.StarTextPrimary

@Composable
fun FilmDetailScreen(
    filmId: Int,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FilmDetailViewModel = viewModel()
) {
    LaunchedEffect(filmId) { viewModel.loadDetail(filmId) }

    val state = viewModel.uiState

    BaseScreen(modifier) {

        when {
            state.isLoading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = StarAccent)
            }

            state.errorMessage != null -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.errorMessage,
                    color = StarTextPrimary
                )
            }

            state.film != null -> {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {

                    item {
                        FilmHeaderCard(
                            film = state.film,
                            onBackClick = onBackClick
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    item {
                        Text(
                            text = state.film.openingCrawl,
                            color = StarTextPrimary,
                            fontSize = 15.sp
                        )

                        Spacer(modifier = Modifier.height(20.dp))
                    }

                    item {
                        Text(
                            text = stringResource(R.string.film_detail_main_characters_title),
                            color = StarAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    items(state.film.mainCharacters) { name ->
                        Text(
                            text = "• $name",
                            color = StarTextPrimary,
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                }
            }
        }
    }
}
