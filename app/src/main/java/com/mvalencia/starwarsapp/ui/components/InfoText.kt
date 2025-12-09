package com.mvalencia.starwarsapp.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.ui.theme.InfoTextColor

@Composable
fun InfoText(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = stringResource(R.string.info_text_format, label, value),
        color = InfoTextColor,
        fontSize = 16.sp,
        modifier = modifier
    )
}
