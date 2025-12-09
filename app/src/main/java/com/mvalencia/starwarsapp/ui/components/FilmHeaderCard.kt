package com.mvalencia.starwarsapp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mvalencia.starwarsapp.data.model.detail.FilmDetail
import com.mvalencia.starwarsapp.ui.theme.StarAccent
import com.mvalencia.starwarsapp.ui.theme.StarSurfaceDark
import com.mvalencia.starwarsapp.ui.theme.StarTextPrimary

@Composable
fun FilmHeaderCard(
    film: FilmDetail,
    onBackClick: () -> Unit
) {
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
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "←",
                    color = StarAccent,
                    fontSize = 26.sp,
                    modifier = Modifier
                        .clickable { onBackClick() }
                        .padding(end = 12.dp)
                )

                Text(
                    text = "EPISODIO ${film.episodeNumber} • ${film.title}",
                    color = StarAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Estreno: ${film.releaseDate}",
                color = StarTextPrimary
            )
            Text(
                text = "Director: ${film.director}",
                color = StarTextPrimary
            )
            Text(
                text = "Productor: ${film.producer}",
                color = StarTextPrimary
            )
        }
    }
}
