package com.example.mojidots.feature.level.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mojidots.feature.level.domain.model.Level
import com.example.mojidots.feature.level.domain.repository.ILevelRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LevelState(
    val levels: List<Level> = emptyList()
)

@HiltViewModel
class LevelViewModel @Inject constructor(
    private val repository: ILevelRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LevelState())
    val uiState: StateFlow<LevelState> = _uiState.asStateFlow()

    init {
        loadLevels()
    }

    private fun loadLevels() {
        viewModelScope.launch {
            // Generate 50 levels
            val levels = repository.generateLevels(50)
            _uiState.value = LevelState(levels = levels)
        }
    }
}
