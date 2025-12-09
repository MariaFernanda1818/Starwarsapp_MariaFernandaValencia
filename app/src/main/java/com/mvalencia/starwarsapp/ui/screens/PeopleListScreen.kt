package com.mvalencia.starwarsapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.mvalencia.starwarsapp.ui.components.PersonRow
import com.mvalencia.starwarsapp.ui.theme.*
import com.mvalencia.starwarsapp.viewmodel.PeopleViewModel

@Composable
fun PeopleListScreen(
    onBackClick: () -> Unit,
    onPersonClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    peopleViewModel: PeopleViewModel = viewModel()
) {
    val state = peopleViewModel.uiState

    BaseScreen(modifier) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(PeopleCardCornerRadius),
                colors = CardDefaults.cardColors(
                    containerColor = PeopleCardBackground
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = PeopleCardHorizontalPadding,
                            vertical = PeopleCardVerticalPadding
                        )
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.people_list_back_arrow),
                            color = StarAccent,
                            fontSize = 26.sp,
                            modifier = Modifier
                                .clickable { onBackClick() }
                                .padding(end = 12.dp)
                        )

                        Text(
                            text = stringResource(R.string.people_list_title),
                            color = StarAccent,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = stringResource(R.string.people_list_search_icon),
                            color = StarAccent,
                            fontSize = 20.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(PeopleHeaderSpacing))

                    OutlinedTextField(
                        value = state.searchQuery,
                        onValueChange = { peopleViewModel.onSearchQueryChange(it) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                text = stringResource(
                                    R.string.people_list_search_placeholder
                                ),
                                color = PeopleSearchPlaceholder
                            )
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = StarTextPrimary,
                            unfocusedTextColor = StarTextPrimary,
                            cursorColor = StarAccent,
                            focusedBorderColor = StarAccent,
                            unfocusedBorderColor = TextFieldBorderUnfocused,
                            focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                            unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(PeopleContentSpacing))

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
                                    peopleViewModel.loadPeople()
                                }
                            )
                        }
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(
                                bottom = 24.dp
                            )
                        ) {
                            items(state.filteredPeople) { person ->
                                PersonRow(
                                    person = person,
                                    onClick = { onPersonClick(person.id) }
                                )
                                Divider(
                                    color = StarDivider,
                                    thickness = 1.dp,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
