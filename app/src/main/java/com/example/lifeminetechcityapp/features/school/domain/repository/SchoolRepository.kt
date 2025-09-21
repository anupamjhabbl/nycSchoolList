package com.example.lifeminetechcityapp.features.school.domain.repository

import com.example.lifeminetechcityapp.features.school.domain.entity.SATScore
import com.example.lifeminetechcityapp.features.school.domain.entity.School

/**
 * Interface defining the contract for accessing school-related data.
 */
interface SchoolRepository {
    suspend fun getSchoolList(): List<School>
    suspend fun getSatScoreList(): List<SATScore>
}
