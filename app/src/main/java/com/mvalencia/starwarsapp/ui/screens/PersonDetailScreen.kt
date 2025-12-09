package com.mvalencia.starwarsapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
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
import com.mvalencia.starwarsapp.ui.components.InfoText
import com.mvalencia.starwarsapp.viewmodel.PersonDetailViewModel
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun PersonDetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PersonDetailViewModel = viewModel()
) {
    val state = viewModel.uiState

    BaseScreen(modifier) {

        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = StarAccent)
                }
            }

            state.errorMessage != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.errorMessage,
                        color = StarTextPrimary,
                        textAlign = TextAlign.Center
                    )
                }
            }

            state.person != null -> {
                val person = state.person

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = StarSurfaceDark
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = PersonDetailCardHorizontalPadding,
                                vertical = PersonDetailCardVerticalPadding
                            )
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = stringResource(R.string.person_detail_back_arrow),
                                color = StarAccent,
                                fontSize = 26.sp,
                                modifier = Modifier
                                    .clickable { onBackClick() }
                                    .padding(end = 12.dp)
                            )

                            Text(
                                text = person.name.uppercase(),
                                color = StarAccent,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(PersonDetailCardSpacing))

                        InfoText(
                            label = stringResource(R.string.person_detail_height_label),
                            value = person.height
                        )
                        InfoText(
                            label = stringResource(R.string.person_detail_weight_label),
                            value = person.mass
                        )
                        InfoText(
                            label = stringResource(R.string.person_detail_gender_label),
                            value = person.gender
                        )
                        InfoText(
                            label = stringResource(R.string.person_detail_homeworld_label),
                            value = person.homeworldName
                        )
                    }
                }

                Spacer(modifier = Modifier.height(PersonDetailSectionSpacing))

                Text(
                    text = stringResource(R.string.person_detail_films_title),
                    color = StarAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(PersonDetailFilmsSpacing))

                person.filmTitles.forEach { title ->
                    Text(
                        text = stringResource(R.string.person_detail_film_item, title),
                        color = StarTextPrimary,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(PersonDetailFilmItemSpacing))
                }
            }
        }
    }
}
