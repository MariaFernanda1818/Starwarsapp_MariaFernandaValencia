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
import com.mvalencia.starwarsapp.data.model.Vehicle
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun VehicleRow(v: Vehicle) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                vertical = VehicleRowVerticalPadding,
                horizontal = VehicleRowHorizontalPadding
            )
    ) {
        Text(
            text = v.name,
            color = StarTextPrimary,
            fontSize = VehicleRowTitleFontSize,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = stringResource(R.string.vehicle_row_model, v.model),
            color = StarTextSecondary,
            fontSize = VehicleRowSubtitleFontSize
        )
        Text(
            text = stringResource(R.string.vehicle_row_manufacturer, v.manufacturer),
            color = StarTextSecondary,
            fontSize = VehicleRowSubtitleFontSize
        )
    }
}
