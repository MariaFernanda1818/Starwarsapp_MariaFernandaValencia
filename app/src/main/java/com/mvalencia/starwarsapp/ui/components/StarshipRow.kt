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
import com.mvalencia.starwarsapp.data.model.Starship
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun StarshipRow(ship: Starship) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = StarshipRowVerticalPadding,
                horizontal = StarshipRowHorizontalPadding
            )
    ) {
        Text(
            text = ship.name,
            color = StarTextPrimary,
            fontSize = StarshipRowTitleFontSize,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = stringResource(R.string.starship_row_model, ship.model),
            color = StarTextSecondary,
            fontSize = StarshipRowSubtitleFontSize
        )
        Text(
            text = stringResource(R.string.starship_row_manufacturer, ship.manufacturer),
            color = StarTextSecondary,
            fontSize = StarshipRowSubtitleFontSize
        )
    }
}
