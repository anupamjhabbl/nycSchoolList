package com.example.lifeminetechcityapp.features.school.data.client

import com.example.lifeminetechcityapp.features.school.domain.entity.SATScore
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import retrofit2.http.GET

/**
 * This interface defines the HTTP operations for retrieving school lists and SAT scores.
 */
interface SchoolClient {
    /**
     * Fetches a list of NYC schools from the API.
     */
    @GET("s3k6-pzi2.json")
    suspend fun getSchoolList(): List<School>

    /**
     * Fetches a list of SAT scores for NYC schools from the API.
     */
    @GET("f9bf-2cp4.json")
    suspend fun getSatScoreList(): List<SATScore>
}
