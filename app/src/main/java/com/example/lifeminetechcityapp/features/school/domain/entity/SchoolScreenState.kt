package com.example.lifeminetechcityapp.features.school.domain.entity

data class SchoolScreenState(
    val isLoading: Boolean = false,
    val schools: List<School>? = null,
    val error: String? = null,
    val isInitialized: Boolean = false
)