package com.mvalencia.starwarsapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.ui.components.BaseScreen
import com.mvalencia.starwarsapp.ui.components.PlanetRow
import com.mvalencia.starwarsapp.ui.theme.*
import com.mvalencia.starwarsapp.viewmodel.PlanetsViewModel

@Composable
fun PlanetsListScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    planetsViewModel: PlanetsViewModel = viewModel()
) {
    val state = planetsViewModel.uiState

    BaseScreen(modifier) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = StarSurfaceDark
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.films_list_back),
                        color = StarAccent,
                        fontSize = 26.sp,
                        modifier = Modifier
                            .clickable { onBackClick() }
                            .padding(end = 12.dp)
                    )

                    Text(
                        text = stringResource(R.string.planets_list_title),
                        color = StarAccent,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                when {
                    state.isLoading -> {
                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center),
                            color = StarAccent
                        )
                    }

                    state.errorMessage != null -> {
                        Column(
                            modifier = Modifier.align(Alignment.Center),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = state.errorMessage,
                                color = StarTextPrimary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = stringResource(R.string.people_list_retry),
                                color = StarAccent,
                                modifier = Modifier.clickable {
                                    planetsViewModel.loadPlanets()
                                }
                            )
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(bottom = 24.dp)
                        ) {
                            items(state.planets) { planet ->
                                PlanetRow(planet)
                                Divider(
                                    color = StarDivider,
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
