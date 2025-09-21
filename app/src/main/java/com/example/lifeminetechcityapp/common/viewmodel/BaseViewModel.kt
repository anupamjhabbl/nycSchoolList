package com.example.lifeminetechcityapp.common.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Abstract base class for ViewModels, providing common state management functionality.
 *
 * This ViewModel manages UI state ([ViewState]) and processes UI events ([ViewEvent]).
 *
 * @param ViewState The type representing the UI state.
 * @param ViewEvent The type representing UI events that the ViewModel can process.
 * @param initialState The initial state for the ViewModel.
 */
abstract class BaseViewModel<ViewState, ViewEvent>(initialState: ViewState) : ViewModel() {

    private val _uiState = MutableStateFlow(initialState)
    /**
     * The observable [StateFlow] representing the current UI state.
     * UI components should collect this flow to react to state changes.
     */
    val uiState: StateFlow<ViewState> = _uiState.asStateFlow()

    /**
     * Updates the UI state by applying the given [update] function to the current state.
     * The update is performed atomically and safely.
     * @param update A lambda function that takes the current [ViewState] and returns the new [ViewState].
     */
    protected fun setState(update: (currentState: ViewState) -> ViewState) {
        _uiState.update(update)
    }

    /**
     * Abstract method to be implemented by subclasses to handle incoming UI events.
     * This method is responsible for processing events and updating the [uiState] or triggering side effects.
     * @param viewEvent The [ViewEvent] to process.
     */
    abstract fun processEvent(viewEvent: ViewEvent)
}
