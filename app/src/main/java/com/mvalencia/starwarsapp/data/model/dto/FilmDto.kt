package com.mvalencia.starwarsapp.data.model.dto

import com.google.gson.annotations.SerializedName
import com.mvalencia.starwarsapp.utils.Constants.EPISODE_ID
import com.mvalencia.starwarsapp.utils.Constants.OPENING_CRAWL
import com.mvalencia.starwarsapp.utils.Constants.RELEASE_DATE

data class FilmDto(
    val title: String,
    @SerializedName(EPISODE_ID) val episodeId: Int,
    @SerializedName(OPENING_CRAWL) val openingCrawl: String,
    val director: String,
    val producer: String,
    @SerializedName(RELEASE_DATE) val releaseDate: String,
    val characters: List<String>,
    val url: String
)