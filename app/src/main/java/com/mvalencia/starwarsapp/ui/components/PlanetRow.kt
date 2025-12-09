package com.mvalencia.starwarsapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.data.model.Planet
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun PlanetRow(planet: Planet) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = PlanetRowVerticalPadding,
                horizontal = PlanetRowHorizontalPadding
            )
    ) {
        Text(
            text = planet.name,
            color = StarTextPrimary,
            fontSize = PlanetRowNameFontSize,
            fontWeight = FontWeight.SemiBold
        )

        Text(
            text = stringResource(R.string.planet_row_climate, planet.climate),
            color = StarTextSecondary,
            fontSize = PlanetRowSubtitleFontSize
        )

        Text(
            text = stringResource(R.string.planet_row_population, planet.population),
            color = StarTextSecondary,
            fontSize = PlanetRowSubtitleFontSize
        )
    }
}
