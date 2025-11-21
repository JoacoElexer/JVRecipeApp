package org.example.project.domain.data

import kotlinx.serialization.Serializable

@Serializable
data class Prompt(
    val ingredients : String
)
