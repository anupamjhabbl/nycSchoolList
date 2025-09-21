package com.example.lifeminetechcityapp.features.school.domain.entity

import com.google.gson.annotations.SerializedName

data class School(
    val dbn: String,

    val boro: String?,

    val academicOpportunities1: String?,

    val academicOpportunities2: String?,

    val neighborhood: String?,

    val location: String?,

    val website: String?,

    val subway: String?,

    val bus: String?,

    val grades2018: String?,

    val finalGrades: String?,

    val directions1: String?,

    val program1: String?,

    val code1: String?,

    val interest1: String?,

    val method1: String?,

    val seats9ge1: String?,

    val grade9geFilledFlag1: String?,

    val grade9geApplicants1: String?,

    val seats9swd1: String?,

    val grade9swdFilledFlag1: String?,

    val grade9swdApplicants1: String?,

    val seats101: String?,

    val admissionsPriority1: String?,

    val admissionsPriority2: String?,

    val admissionsPriority3: String?,

    val grade9geApplicantsPerSeat1: String?,

    val grade9swdApplicantsPerSeat1: String?,

    val city: String?,

    val zip: String?,

    val latitude: String?,

    val longitude: String?,

    val bin: String?,

    val bbl: String?,

    val nta: String?,

    val borough: String?,

    val satScore: SATScore?,

    val finalAcademicOpportunity: List<String>,

    val finalExtraCurricularActivities: List<String>,

    val finalSchoolSports: List<String>,

    val finalRequirements: List<String>,

    val finalAdmissionPriorities: List<String>,

    @SerializedName("school_name")
    val schoolName: String = "",

    @SerializedName("overview_paragraph")
    val overviewParagraph: String?,

    @SerializedName("school_10th_seats")
    val school10thSeats: String?,

    @SerializedName("building_code")
    val buildingCode: String?,

    @SerializedName("ell_programs")
    val ellPrograms: String?,

    @SerializedName("phone_number")
    val phoneNumber: String?,

    @SerializedName("fax_number")
    val faxNumber: String?,

    @SerializedName("school_email")
    val schoolEmail: String?,

    @SerializedName("offer_rate1")
    val offerRate1: String?,

    @SerializedName("total_students")
    val totalStudents: String?,

    @SerializedName("extracurricular_activities")
    val extracurricularActivities: String?,

    @SerializedName("school_sports")
    val schoolSports: String?,

    @SerializedName("attendance_rate")
    val attendanceRate: String?,

    @SerializedName("pct_stu_enough_variety")
    val pctStuEnoughVariety: String?,

    @SerializedName("pct_stu_safe")
    val pctStuSafe: String?,

    @SerializedName("school_accessibility_description")
    val schoolAccessibilityDescription: String?,

    @SerializedName("primary_address_line_1")
    val primaryAddressLine1: String?,

    @SerializedName("requirement1_1")
    val requirement1: String?,

    @SerializedName("requirement2_1")
    val requirement2: String?,

    @SerializedName("requirement3_1")
    val requirement3: String?,

    @SerializedName("requirement4_1")
    val requirement4: String?,

    @SerializedName("requirement5_1")
    val requirement5: String?,

    @SerializedName("community_board")
    val communityBoard: String?,

    @SerializedName("council_district")
    val councilDistrict: String?,

    @SerializedName("census_tract")
    val censusTract: String?,

    @SerializedName("state_code")
    val stateCode: String?,
)

