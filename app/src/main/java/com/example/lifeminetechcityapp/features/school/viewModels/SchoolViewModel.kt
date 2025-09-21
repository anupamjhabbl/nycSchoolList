package com.example.lifeminetechcityapp.features.school.viewModels

import androidx.lifecycle.viewModelScope
import com.example.lifeminetechcityapp.common.viewmodel.BaseViewModel
import com.example.lifeminetechcityapp.features.common.utils.SafeIOUtils
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import com.example.lifeminetechcityapp.features.school.domain.entity.SchoolScreenState
import com.example.lifeminetechcityapp.features.school.domain.usecases.SchoolDataUseCase
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

/**
 * ViewModel for the School feature, responsible for fetching and managing school-related data.
 * @param schoolDataUseCase The use case responsible for providing school and SAT score data.
 */
class SchoolViewModel(
    private val schoolDataUseCase: SchoolDataUseCase
) : BaseViewModel<SchoolScreenState, SchoolIntent.SchoolViewEvent>(SchoolScreenState()) {

    /**
     * Fetches the list of schools and the SAT scores asynchronously.
     * Once both calls complete, it attempts to merge the SAT scores into their respective schools
     * based on the DBN (District Borough Number).
     * and then updates it in the state.
     */
    private fun fetchSchoolData() {
        setState { it.copy(isLoading = true, error = null, isInitialized = true) }

        viewModelScope.launch {
            val schoolsDeferred = async { SafeIOUtils.safeCall { schoolDataUseCase.getSchoolList() } }
            val satScoresDeferred = async { SafeIOUtils.safeCall { schoolDataUseCase.getSatScoreList() } }

            val schoolsResult = schoolsDeferred.await()
            val satScoresResult = satScoresDeferred.await()

            schoolsResult.onSuccess { schoolsList ->
                satScoresResult.onSuccess { satScoresList ->
                    val satScoresMap = satScoresList.associateBy { it.dbn }
                    val updatedSchools = schoolsList.map {
                        it.copy(satScore = satScoresMap[it.dbn])
                    }
                    setState {
                        it.copy(
                            isLoading = false,
                            schools = updatedSchools,
                            error = null
                        )
                    }
                }
                satScoresResult.onFailure { satError ->
                    setState { it.copy(isLoading = false, schools = schoolsList, error = null) }
                }
            }
            schoolsResult.onFailure { schoolError ->
                val errorMessage = schoolError.message
                setState { it.copy(isLoading = false, error = errorMessage) }
            }
        }
    }

    /**
     * @param viewEvent The event from the UI to be processed.
     */
    override fun processEvent(viewEvent: SchoolIntent.SchoolViewEvent) {
        when (viewEvent) {
            SchoolIntent.SchoolViewEvent.FetchSchoolData -> fetchSchoolData()
        }
    }

    /**
     * Retrieves a specific [School] object from the current UI state by its DBN.
     * @return The [School] object if found, or `null` if the DBN is null or no matching school exists.
     */
    fun getSchoolDetail(schoolDbn: String?): School? {
        return schoolDbn?.let { dbn ->
            uiState.value.schools?.find { it.dbn == dbn }
        }
    }
}
