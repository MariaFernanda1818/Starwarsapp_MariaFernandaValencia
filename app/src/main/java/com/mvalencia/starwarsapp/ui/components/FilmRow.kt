package com.mvalencia.starwarsapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mvalencia.starwarsapp.R
import com.mvalencia.starwarsapp.data.model.Film
import com.mvalencia.starwarsapp.ui.theme.*

@Composable
fun FilmRow(
    film: Film,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {

            Text(
                text = stringResource(
                    R.string.film_row_episode,
                    film.episodeNumber,
                    film.title
                ),
                color = StarTextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = stringResource(
                    R.string.film_row_release,
                    film.releaseDate
                ),
                color = StarTextSecondary,
                fontSize = 13.sp
            )
        }

        Text(
            text = stringResource(R.string.film_row_arrow),
            color = StarAccent,
            fontSize = 18.sp
        )
    }
}
