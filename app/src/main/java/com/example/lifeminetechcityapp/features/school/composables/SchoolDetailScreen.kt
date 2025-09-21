package com.example.lifeminetechcityapp.features.school.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lifeminetechcityapp.R
import com.example.lifeminetechcityapp.common.Constants
import com.example.lifeminetechcityapp.features.common.composables.ComposeViewUtils
import com.example.lifeminetechcityapp.features.school.domain.entity.SATScore
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import com.example.lifeminetechcityapp.features.school.viewModels.SchoolViewModel

/**
 * Composable function that displays the detailed information for a specific school.
 * It retrieves school details from the [viewModel] based on the [schoolDbn].
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchoolDetailScreen(
    schoolDbn: String?,
    viewModel: SchoolViewModel,
    onBackClick: () -> Unit
) {
    val scrollState = rememberScrollState()
    val school = viewModel.getSchoolDetail(schoolDbn)

    if (school == null) {
        ComposeViewUtils.FullScreenErrorComposable(stringResource(R.string.no_detail_available))
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        ComposeViewUtils.TextView(
                            text = stringResource(R.string.school_detail),
                            fontSize = 18.sp,
                            modifier = Modifier.padding(horizontal = 12.dp)
                        )
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onBackClick,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent
                    )
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(16.dp)
            ) {
                SchoolHeaderSection(school = school)

                Spacer(Modifier.height(16.dp))

                OverViewSection(school.overviewParagraph)

                HorizontalDivider()

                school.finalAcademicOpportunity.takeIf {it.isNotEmpty()}?.let {
                    AcademicsSectionView(school.finalAcademicOpportunity)
                    HorizontalDivider()
                }

                school.finalExtraCurricularActivities.takeIf { it.isNotEmpty() }?.let {
                    ExtraCurricularSectionView(it)
                    HorizontalDivider()
                }

                school.finalSchoolSports.takeIf { it.isNotEmpty() }?.let {
                    SportsSectionView(it)
                    HorizontalDivider()
                }

                school.finalRequirements.takeIf { it.isNotEmpty() }?.let {
                    RequirementsView(it)
                    HorizontalDivider()
                }

                school.finalAdmissionPriorities.takeIf {it.isNotEmpty() }?.let {
                    PrioritiesView(school.finalAdmissionPriorities)
                    HorizontalDivider()
                }

                school.offerRate1?.takeIf { it.isNotEmpty() }?.let {
                    OfferRateView(it)
                    HorizontalDivider()
                }

                school.satScore?.let { satScore ->
                    SatScoreView(satScore)
                    HorizontalDivider()
                }

                ContactInfoView(school)

                HorizontalDivider()

                val hasTransportInfo = !school.subway.isNullOrBlank() || !school.bus.isNullOrBlank()
                if (hasTransportInfo) {
                    TransportationInfoView(school)
                    HorizontalDivider()
                }

                val hasAccessibilityOrSafetyInfo = school.schoolAccessibilityDescription != null ||
                        school.attendanceRate != null ||
                        school.pctStuSafe != null

                if (hasAccessibilityOrSafetyInfo) {
                    AccessibilityInfoView(school)
                }
            }
        }
    }
}

/**
 * Displays the overview section for a school.
 */
@Composable
fun OverViewSection(overView: String?) {
    InfoSection(title = stringResource(R.string.overview_heading)) {
        ComposeViewUtils.TextView(text = overView ?: stringResource(R.string.no_overview_available))
    }
}

/**
 * Displays transportation information (subway and bus) for a school.
 */
@Composable
fun TransportationInfoView(school: School) {
    InfoSection(title = stringResource(R.string.transport_heading)) {
        school.subway?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = "\ud83d\ude87 $it")
        }
        school.bus?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = "\ud83d\ude8c $it")
        }
    }
}

/**
 * Displays accessibility and safety information for a school, including description, attendance rate, and safety percentage.
 */
@Composable
fun AccessibilityInfoView(school: School) {
    InfoSection(title = stringResource(R.string.accessibility_heading)) {
        school.schoolAccessibilityDescription?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = stringResource(R.string.accessibility_description, it))
        }
        school.attendanceRate?.toFloatOrNull()?.let {
            ComposeViewUtils.TextView(text = stringResource(R.string.attendance, (it * 100).toInt()))
        }
        school.pctStuSafe?.toFloatOrNull()?.let {
            ComposeViewUtils.TextView(text = stringResource(R.string.feel_safe, (it * 100).toInt()))
        }
    }
}

/**
 * Displays contact information for a school, including address, phone number, email, and website.
 */
@Composable
fun ContactInfoView(school: School) {
    InfoSection(title = stringResource(R.string.contacts_heading)) {
        school.primaryAddressLine1?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = "\ud83d\udccd $it")
        }

        Spacer(Modifier.height(3.dp))

        school.phoneNumber?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = "\ud83d\udcde $it")
        }

        Spacer(Modifier.height(3.dp))

        school.schoolEmail?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = "\u2709\ufe0f $it")
        }

        Spacer(Modifier.height(3.dp))

        school.website?.takeIf { it.isNotBlank() }?.let {
            ComposeViewUtils.TextView(text = "\ud83c\udf10 $it")
        }
    }
}

/**
 * Displays SAT scores (Math, Reading, Writing) for a school using [ScoreBar] composables.
 */
@Composable
fun SatScoreView(satScore: SATScore) {
    InfoSection(title = stringResource(R.string.sat_score_heading)) {
        ScoreBar(
            label = stringResource(R.string.math),
            score = satScore.math?.toIntOrNull(),
            max = 800
        )

        ScoreBar(
            label = stringResource(R.string.reading),
            score = satScore.reading?.toIntOrNull(),
            max = 800
        )

        ScoreBar(
            label = stringResource(R.string.writing),
            score = satScore.writing?.toIntOrNull(),
            max = 800
        )
    }
}

/**
 * Displays the offer rate for a school.
 */
@Composable
fun OfferRateView(offerRate: String) {
    InfoSection(title = stringResource(R.string.offer_rate_heading)) {
        ComposeViewUtils.TextView(text = offerRate)
    }
}

/**
 * Displays the admission priorities for a school as a list.
 */
@Composable
fun PrioritiesView(admissionPriorities: List<String>) {
    InfoSection(title = stringResource(R.string.priorities_heading)) {
        admissionPriorities.forEach { priority ->
            ComposeViewUtils.TextView(text = "• $priority")
        }
    }
}

/**
 * Displays the admission requirements for a school as a list.
 */
@Composable
fun RequirementsView(requirements: List<String>) {
    InfoSection(title = stringResource(R.string.requirements_heading)) {
        requirements.forEach { requirement ->
            ComposeViewUtils.TextView(text = "• $requirement")
        }
    }
}

/**
 * Displays the available sports at a school using a [FlowView].
 */
@Composable
fun SportsSectionView(sports: List<String>) {
    InfoSection(title = stringResource(R.string.sports_heading)) {
        FlowView(sports)
    }
}

/**
 * Displays the extracurricular activities available at a school using a [FlowView].
 */
@Composable
fun ExtraCurricularSectionView(activities: List<String>) {
    InfoSection(title = stringResource(R.string.extra_curricular_heading)) {
        FlowView(activities)
    }
}

/**
 * Displays academic opportunities available at a school as a list.
 */
@Composable
fun AcademicsSectionView(academicOpportunities: List<String>) {
    InfoSection(title = stringResource(R.string.academics_opportunity_heading)) {
        academicOpportunities.forEach { opportunity ->
            ComposeViewUtils.TextView(text = "• $opportunity")
        }
    }
}

/**
 * A simple horizontal divider with a specific height and background color.
 */
@Composable
fun HorizontalDivider() {
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(MaterialTheme.colorScheme.tertiary)
    )
}

/**
 * Displays the header section for a school, including its name, neighborhood, grades, and total students.
 */
@Composable
fun SchoolHeaderSection(school: School) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ComposeViewUtils.TitleTextView(
            text = school.schoolName,
            textAlign = TextAlign.Center,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(4.dp))

        ComposeViewUtils.TextView(
            text = "${school.neighborhood ?: ""}, ${school.borough.orEmpty()}",
        )

        Spacer(Modifier.height(2.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            ComposeViewUtils.TextView(text = stringResource(R.string.grades))
            ComposeViewUtils.TextView(text = school.grades2018 ?: Constants.NOT_ASSIGNED)
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(12.dp),
                tint = MaterialTheme.colorScheme.secondary
            )
            ComposeViewUtils.TextView(text = school.finalGrades ?: Constants.NOT_ASSIGNED)
        }

        Spacer(Modifier.height(2.dp))

        school.totalStudents?.let {
            ComposeViewUtils.TextView(text = stringResource(R.string.students, it))
        }
    }
}

/**
 * A composable that arranges a list of items (strings) in a flow layout using [AssistChip]s.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowView(itemList: List<String>) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        itemList.forEach { item ->
            AssistChip(
                onClick = {},
                label = {
                    ComposeViewUtils.TextView(
                        text = item
                    )
                },
                modifier = Modifier.padding(4.dp),
                shape = RoundedCornerShape(8.dp)
            )
        }
    }
}

/**
 * A generic section composable that displays a title and content.
 */
@Composable
fun InfoSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 12.dp)) {
        ComposeViewUtils.TitleTextView(
            text = title,
            fontSize = 18.sp
        )
        Spacer(Modifier.height(6.dp))
        content()
    }
}

/**
 * Displays a labeled score bar with a [LinearProgressIndicator].
 */
@Composable
fun ScoreBar(
    label: String,
    score: Int?,
    max: Int
) {
    if (score != null) {
        Column(modifier = Modifier.padding(vertical = 6.dp)) {
            ComposeViewUtils.TextView(text = "$label: $score")

            Spacer(Modifier.height(6.dp))

            LinearProgressIndicator(
                progress = { (score.toFloat() / max.toFloat()).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = ProgressIndicatorDefaults.linearColor,
                trackColor = ProgressIndicatorDefaults.linearTrackColor,
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
        }
    }
}

