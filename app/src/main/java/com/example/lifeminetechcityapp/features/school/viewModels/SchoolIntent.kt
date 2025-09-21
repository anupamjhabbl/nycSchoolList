package com.example.lifeminetechcityapp.features.school.viewModels

/**
 * Defines the intents or events that can be processed by the [SchoolViewModel].
 * This class acts as a container for different types of events originating from the UI.
 */
class SchoolIntent {
    sealed interface SchoolViewEvent {
        object FetchSchoolData : SchoolViewEvent
    }
}
