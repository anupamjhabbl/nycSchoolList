package com.example.lifeminetechcityapp.features.school.viewModels

import app.cash.turbine.test
import com.example.lifeminetechcityapp.features.common.utils.SafeIOUtils
import com.example.lifeminetechcityapp.features.school.domain.entity.SATScore
import com.example.lifeminetechcityapp.features.school.domain.entity.School
import com.example.lifeminetechcityapp.features.school.domain.entity.SchoolScreenState
import com.example.lifeminetechcityapp.features.school.domain.usecases.SchoolDataUseCase
import io.mockk.every
import io.mockk.mockkStatic
import io.mockk.unmockkAll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.mockStatic
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class SchoolViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var schoolDataUseCaseMock: SchoolDataUseCase
    private lateinit var viewModel: SchoolViewModel
    private val mockSchool = School(
        dbn = "01M292",
        schoolName = "School A",
        finalAcademicOpportunity = listOf("Science Program", "Math Honors"),
        finalExtraCurricularActivities = listOf("Drama Club", "Debate Team"),
        finalSchoolSports = listOf("Basketball", "Soccer"),
        finalRequirements = listOf("Transcript", "Recommendation Letter"),
        finalAdmissionPriorities = listOf("Local Students", "Sibling Preference"),
        boro = "Manhattan",
        academicOpportunities1 = "AP Courses",
        academicOpportunities2 = "IB Program",
        neighborhood = "Harlem",
        location = "123 Main St, New York, NY",
        website = "https://www.schoola.edu",
        subway = "2, 3, A, B, C, D",
        bus = "M1, M2, M3",
        grades2018 = "9-12",
        finalGrades = "9-12",
        directions1 = "Take 2 or 3 train to 125th St",
        program1 = "STEM Focus",
        code1 = "SCI01",
        interest1 = "Science and Technology",
        method1 = "Lottery",
        seats9ge1 = "120",
        grade9geFilledFlag1 = "Y",
        grade9geApplicants1 = "200",
        seats9swd1 = "10",
        grade9swdFilledFlag1 = "N",
        grade9swdApplicants1 = "8",
        seats101 = "5",
        admissionsPriority1 = "Local",
        admissionsPriority2 = "Sibling",
        admissionsPriority3 = "Diversity",
        grade9geApplicantsPerSeat1 = "1.67",
        grade9swdApplicantsPerSeat1 = "0.8",
        city = "New York",
        zip = "10027",
        latitude = "40.8116",
        longitude = "-73.9465",
        bin = "1012345",
        bbl = "2012345678",
        nta = "Harlem",
        borough = "Manhattan",
        satScore = null, // you can provide a mock SATScore if needed
        overviewParagraph = "A great school for students interested in STEM and arts.",
        school10thSeats = "50",
        buildingCode = "M292",
        ellPrograms = "ELL Support",
        phoneNumber = "212-555-1234",
        faxNumber = "212-555-5678",
        schoolEmail = "info@schoola.edu",
        offerRate1 = "80%",
        totalStudents = "500",
        extracurricularActivities = "Music, Art, Drama",
        schoolSports = "Basketball, Soccer, Volleyball",
        attendanceRate = "95%",
        pctStuEnoughVariety = "90%",
        pctStuSafe = "85%",
        schoolAccessibilityDescription = "Wheelchair accessible",
        primaryAddressLine1 = "123 Main St",
        requirement1 = "Transcript",
        requirement2 = "Recommendation Letter",
        requirement3 = "Essay",
        requirement4 = "Interview",
        requirement5 = "Application Form",
        communityBoard = "10",
        councilDistrict = "9",
        censusTract = "123",
        stateCode = "NY"
    )

    private val mockSatScore = SATScore(dbn = "01M292", math = "500", reading = "550", writing = "520", schoolName = "School A", numOfSatTestTakers = "100")

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        mockkStatic(Dispatchers::class)
        every { Dispatchers.IO } returns testDispatcher
        schoolDataUseCaseMock = mock()
        viewModel = SchoolViewModel(schoolDataUseCaseMock)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain() // Reset main dispatcher after tests
        unmockkAll()
    }

    @Test
    fun `initial state is correct`() = runTest {
        val initialState = SchoolScreenState()
        assertEquals(initialState, viewModel.uiState.value)
        assertTrue(viewModel.uiState.value.schools.isNullOrEmpty())
        assertNull(viewModel.uiState.value.error)
        assertTrue(!viewModel.uiState.value.isLoading)
        assertTrue(!viewModel.uiState.value.isInitialized)
    }

    @Test
    fun `processEvent FetchSchoolData success updates state with schools and SAT scores`() = runTest(testDispatcher) {
        val schools = listOf(mockSchool)
        val satScores = listOf(mockSatScore)
        val expectedSchoolWithSat = schools.first().copy(satScore = satScores.first())

        whenever(schoolDataUseCaseMock.getSchoolList()).thenReturn(schools)
        whenever(schoolDataUseCaseMock.getSatScoreList()).thenReturn(satScores)

        viewModel.uiState.test {
            assertEquals(SchoolScreenState(isLoading = false, isInitialized = false), awaitItem())

            viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)

            assertEquals(SchoolScreenState(isLoading = true, isInitialized = true), awaitItem())

            testDispatcher.scheduler.advanceUntilIdle()

            val finalState = awaitItem()
            assertEquals(false, finalState.isLoading)
            assertEquals(listOf(expectedSchoolWithSat), finalState.schools)
            assertNull(finalState.error)
            assertTrue(finalState.isInitialized)

            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `processEvent FetchSchoolData school list error updates state with error`() = runTest(testDispatcher) {
        val errorMessage = "Network error fetching schools"
        whenever(schoolDataUseCaseMock.getSchoolList()).thenThrow(RuntimeException(errorMessage))
        whenever(schoolDataUseCaseMock.getSatScoreList()).thenReturn(emptyList())

        viewModel.uiState.test {
            assertEquals(SchoolScreenState(isLoading = false, isInitialized = false), awaitItem())

            viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)

            assertEquals(SchoolScreenState(isLoading = true, isInitialized = true, error = null), awaitItem())

            testDispatcher.scheduler.advanceUntilIdle()

            val errorState = awaitItem()
            assertEquals(false, errorState.isLoading)
            assertNull(errorState.schools)
            assertEquals(errorMessage, errorState.error)
            assertTrue(errorState.isInitialized)

            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `processEvent FetchSchoolData SAT score error updates state with error`() = runTest(testDispatcher) {
        val schools = listOf(mockSchool)
        val errorMessage = "Network error fetching SAT scores"

        whenever(schoolDataUseCaseMock.getSchoolList()).thenReturn(schools)
        whenever(schoolDataUseCaseMock.getSatScoreList()).thenThrow(RuntimeException(errorMessage))

        viewModel.uiState.test {
            assertEquals(SchoolScreenState(isLoading = false, isInitialized = false), awaitItem())

            viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)

            assertEquals(SchoolScreenState(isLoading = true, isInitialized = true, error = null), awaitItem())

            testDispatcher.scheduler.advanceUntilIdle()

            val errorState = awaitItem()
            assertEquals(false, errorState.isLoading)
            assertNull(errorState.error)
            assertTrue(errorState.isInitialized)
            assertEquals(schools, errorState.schools)

            cancelAndConsumeRemainingEvents()
        }
    }

    @Test
    fun `getSchoolDetail school exists returns school`() = runTest(testDispatcher) {
        mockStatic(SafeIOUtils::class.java).use { mockedSafeIO ->

            val school1 = mockSchool.copy("01M292")
            val school2 = mockSchool.copy("01M293")
            val schools = listOf(school1, school2)

            whenever(schoolDataUseCaseMock.getSchoolList()).thenReturn(schools)
            whenever(schoolDataUseCaseMock.getSatScoreList()).thenReturn(emptyList())

            viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)
            testDispatcher.scheduler.advanceUntilIdle()

            val foundSchool = viewModel.getSchoolDetail("01M292")
            assertNotNull(foundSchool)
            assertEquals("School A", foundSchool?.schoolName)
        }
    }

    @Test
    fun `getSchoolDetail school does not exist returns null`() = runTest(testDispatcher) {
        val schools = listOf(mockSchool)
        whenever(schoolDataUseCaseMock.getSchoolList()).thenReturn(schools)
        whenever(schoolDataUseCaseMock.getSatScoreList()).thenReturn(emptyList())
        viewModel.processEvent(SchoolIntent.SchoolViewEvent.FetchSchoolData)
        testDispatcher.scheduler.advanceUntilIdle()

        val foundSchool = viewModel.getSchoolDetail("NON_EXISTENT_DBN")
        assertNull(foundSchool)
    }

    @Test
    fun `getSchoolDetail dbn is null returns null`() {
        val foundSchool = viewModel.getSchoolDetail(null)
        assertNull(foundSchool)
    }
}
