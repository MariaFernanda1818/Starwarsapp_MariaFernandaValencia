package com.mvalencia.starwarsapp.data.model.response

import com.mvalencia.starwarsapp.data.model.dto.PersonDto

data class PeopleResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<PersonDto>
)