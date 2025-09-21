package com.example.lifeminetechcityapp.features.school.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.lifeminetechcityapp.R
import com.example.lifeminetechcityapp.features.common.composables.ComposeViewUtils
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import com.example.lifeminetechcityapp.features.school.viewModels.SchoolIntent
import com.example.lifeminetechcityapp.features.school.viewModels.SchoolViewModel

/**
 * Composable function that displays the main screen for the school list feature.
 * It observes the UI state from the [viewModel] and displays loading, error, or content accordingly.
 * It also triggers an initial data fetch when the composable enters the composition.
 *
 * @param viewModel The [SchoolViewModel] instance used to fetch and manage school data.
 * @param onItemClick Lambda function to be invoked when a school item in the list is clicked,
 * passing the DBN (District Borough Number) of the selected school.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchoolListScreen(
    viewModel: SchoolViewModel,
    onItemClick: (String) -> Unit,
) {
    val schoolDataState by viewModel.uiState.collectAsStateWithLifecycle()

    // Fetch school data when the screen is first launched
    LaunchedEffect(Unit) {
        if (!schoolDataState.isInitialized) {
            viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)
        }
    }

    Scaffold(
        topBar = {}
    ) { innerPadding ->
        when {
            schoolDataState.isLoading || !schoolDataState.isInitialized -> {
                ComposeViewUtils.FullScreenLoading()
            }
            schoolDataState.error != null -> {
                ComposeViewUtils.FullScreenErrorComposable(
                    errorString = schoolDataState.error.orEmpty(),
                    hasActionButton = true,
                    onActionButtonClick = {         // Retry fetching data on button click
                        viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)
                    }
                )
            }
            else -> {
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    ComposeViewUtils.TitleTextView(
                        text = stringResource(R.string.new_york_city_school)
                    )

                    Spacer(Modifier.height(16.dp))

                    SchoolListView(schoolDataState.schools.orEmpty()) { schoolDbn ->
                        onItemClick(schoolDbn)
                    }
                }
            }
        }
    }
}

/**
 * Each item in the list is clickable and triggers the [onItemClick] callback.
 */
@Composable
fun SchoolListView(
    schoolList: List<School>,
    onItemClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        itemsIndexed(
            items = schoolList,
            key = { _, item ->
                item.dbn // Use school DBN as a unique key for items
            }
        ) { index, school ->
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .padding(0.dp, 8.dp)
                    .clickable {
                        onItemClick(school.dbn)
                    }
                    .fillMaxWidth()
                    .padding(16.dp, 8.dp),
            ) {
                ComposeViewUtils.TextView(
                    text = school.schoolName
                )
            }

            // Add a thin divider between items, except for the last one
            if (index < schoolList.size - 1) {
                Spacer(Modifier.height(2.dp).fillMaxWidth().background(MaterialTheme.colorScheme.tertiary))
            }
        }
    }
}
