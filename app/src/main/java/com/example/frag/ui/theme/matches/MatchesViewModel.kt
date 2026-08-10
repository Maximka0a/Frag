package com.example.frag.ui.theme.matches

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.frag.data.repository.MatchRepositoryImpl
import com.example.frag.domain.model.Match
import com.example.frag.domain.repository.MatchRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface MatchesUiState{
    data object Loading: MatchesUiState
    data class Success(val matches: List<Match>): MatchesUiState
    data class Error(val message: String) :  MatchesUiState
}

@HiltViewModel
class MatchesViewModel @Inject  constructor(
    private val repository: MatchRepository
): ViewModel() {

    val uiState: StateFlow<MatchesUiState> = repository.observeMatch()
        .map<List<Match>, MatchesUiState> { MatchesUiState.Success(it) }
        .catch { emit(MatchesUiState.Error(it.message?: "Ошибка")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = MatchesUiState.Loading
        )

    init {
        refresh()
    }
    fun refresh() {
        viewModelScope.launch {
            try {
                repository.refresh()
            } catch (e: Exception) {
                Log.e("MatchesViewModel", "Refresh error", e)
            }
        }
    }
}