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
import com.mvalencia.starwarsapp.ui.StarshipsVehiclesViewModel
import com.mvalencia.starwarsapp.ui.components.BaseScreen
import com.mvalencia.starwarsapp.ui.components.StarshipRow
import com.mvalencia.starwarsapp.ui.components.VehicleRow
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun StarshipsVehiclesScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    vm: StarshipsVehiclesViewModel = viewModel()
) {
    val state = vm.uiState

    BaseScreen(modifier) {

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
                    .padding(
                        horizontal = StarshipsHeaderHorizontalPadding,
                        vertical = StarshipsHeaderVerticalPadding
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.starships_vehicles_back_arrow),
                    color = StarAccent,
                    fontSize = 26.sp,
                    modifier = Modifier
                        .clickable { onBackClick() }
                        .padding(end = 12.dp)
                )

                Text(
                    text = stringResource(R.string.starships_vehicles_title),
                    color = StarAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(StarshipsHeaderSpacing))

        Box(modifier = Modifier.fillMaxSize()) {
            when {
                state.isLoading -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = StarAccent
                )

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
                                vm.reload()
                            }
                        )
                    }
                }

                else -> LazyColumn(
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.starships_vehicles_section_starships),
                            color = StarAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = StarshipsSectionTitleSize
                        )
                        Spacer(modifier = Modifier.height(StarshipsSectionSpacing))
                    }

                    items(state.starships) { ship ->
                        StarshipRow(ship)
                    }

                    item {
                        Spacer(modifier = Modifier.height(StarshipsBetweenSectionsSpacing))
                        Text(
                            text = stringResource(R.string.starships_vehicles_section_vehicles),
                            color = StarAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = StarshipsSectionTitleSize
                        )
                        Spacer(modifier = Modifier.height(StarshipsSectionSpacing))
                    }

                    items(state.vehicles) { v ->
                        VehicleRow(v)
                    }
                }
            }
        }
    }
}
