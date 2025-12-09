package com.mvalencia.starwarsapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.ui.components.HomeButton
import com.mvalencia.starwarsapp.ui.components.StarfieldBackground
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun HomeScreen(
    onPeopleClick: () -> Unit,
    onFilmsClick: () -> Unit,
    onPlanetsClick: () -> Unit,
    onStarshipsVehiclesClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = StarBackground
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            StarfieldBackground()

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(StarHomeOverlay)
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = HomePaddingHorizontal),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = stringResource(R.string.home_title),
                    color = StarHomeTitle,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontSize = HomeTitleSize,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = HomeTitleLineHeight
                    ),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Spacer(modifier = Modifier.height(HomeTitleSpacing))

                HomeButton(
                    text = stringResource(R.string.home_people),
                    onClick = onPeopleClick
                )

                Spacer(modifier = Modifier.height(HomeButtonSpacing))

                HomeButton(
                    text = stringResource(R.string.home_films),
                    onClick = onFilmsClick
                )

                Spacer(modifier = Modifier.height(HomeButtonSpacing))

                HomeButton(
                    text = stringResource(R.string.home_planets),
                    onClick = onPlanetsClick
                )

                Spacer(modifier = Modifier.height(HomeButtonSpacing))

                HomeButton(
                    text = stringResource(R.string.home_starships_vehicles),
                    onClick = onStarshipsVehiclesClick
                )
            }
        }
    }
}
