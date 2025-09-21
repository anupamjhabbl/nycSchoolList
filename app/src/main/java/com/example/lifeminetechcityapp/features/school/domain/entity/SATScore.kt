package com.example.lifeminetechcityapp.features.school.domain.entity

import com.google.gson.annotations.SerializedName

data class SATScore(
    val dbn: String,

    @SerializedName("school_name")
    val schoolName: String,

    @SerializedName("num_of_sat_test_takers")
    val numOfSatTestTakers: String?,

    @SerializedName("sat_critical_reading_avg_score")
    val reading: String?,

    @SerializedName("sat_math_avg_score")
    val math: String?,

    @SerializedName("sat_writing_avg_score")
    val writing: String?
)