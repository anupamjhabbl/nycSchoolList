package com.example.lifeminetechcityapp.features.school.domain.usecases

import com.example.lifeminetechcityapp.features.school.domain.entity.SATScore
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import com.example.lifeminetechcityapp.features.school.domain.repository.SchoolRepository

/**
 * Use case for fetching and processing school-related data.
 * @param schoolRepository The repository responsible for providing cleaned, formatted and filtered school and SAT score data from a data source.
 */
class SchoolDataUseCase(
    val schoolRepository: SchoolRepository
) {
    /**
     * Retrieves a list of schools after processing them.
     * @return A list of [School] objects with processed data.
     */
    suspend fun getSchoolList(): List<School> {
        return processResponse(schoolRepository.getSchoolList())
    }

    /**
     * Processes a list of [School] objects to consolidate and clean up certain fields.
     * @return A new list of [School] objects with consolidated and cleaned fields.
     */
    private fun processResponse(schoolList: List<School>): List<School> {
        return schoolList.map { school ->
            val academicOpportunities = listOfNotNull(school.academicOpportunities1, school.academicOpportunities2).filter { it.isNotBlank() }
            val extraCurricularActivities = school.extracurricularActivities?.split(", ")?.map { it.trim() }?.filter { it.isNotBlank() }.orEmpty()
            val sports = school.schoolSports?.split(", ")?.map { it.trim() }?.filter { it.isNotBlank() }.orEmpty()
            val requirements = listOfNotNull(school.requirement1, school.requirement2, school.requirement3, school.requirement4, school.requirement5).filter { it.isNotBlank() }
            val admissionPriorities = listOfNotNull(school.admissionsPriority1, school.admissionsPriority2, school.admissionsPriority3).filter { it.isNotBlank() }
            school.copy(
                finalAcademicOpportunity = academicOpportunities,
                finalExtraCurricularActivities = extraCurricularActivities,
                finalSchoolSports = sports,
                finalRequirements = requirements,
                finalAdmissionPriorities = admissionPriorities
            )
        }
    }

    /**
     * Retrieves a list of SAT scores from the repository.
     * @return A list of [SATScore] objects, ensuring each has a valid DBN.
     */
    suspend fun getSatScoreList(): List<SATScore> {
        return schoolRepository.getSatScoreList().filter { it.dbn.isNotBlank() }
    }
}
