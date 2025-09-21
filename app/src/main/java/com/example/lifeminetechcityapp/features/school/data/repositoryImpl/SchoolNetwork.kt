package com.example.lifeminetechcityapp.features.school.data.repositoryImpl

import com.example.lifeminetechcityapp.features.school.data.client.SchoolClient
import com.example.lifeminetechcityapp.features.school.domain.entity.SATScore
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import com.example.lifeminetechcityapp.features.school.domain.repository.SchoolRepository

/**
 * Network implementation of the [SchoolRepository].
 * This class is responsible for fetching school and SAT score data from a remote source
 * using the [SchoolClient].
 */
class SchoolNetwork(
    val schoolClient: SchoolClient
) : SchoolRepository {
    /**
     * @return A list of [School] objects obtained from the network.
     * @throws Exception if the network request fails or an error occurs during data fetching.
     */
    override suspend fun getSchoolList(): List<School> {
        return schoolClient.getSchoolList()
    }

    /**
     * @return A list of [SATScore] objects obtained from the network.
     * @throws Exception if the network request fails or an error occurs during data fetching.
     */
    override suspend fun getSatScoreList(): List<SATScore> {
        return schoolClient.getSatScoreList()
    }
}
