package com.example.mojidots.feature.menu.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mojidots.feature.level.domain.repository.ILevelProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val levelProgressRepository: ILevelProgressRepository
) : ViewModel() {
    
    private val _currentLevel = MutableStateFlow(1)
    val currentLevel: StateFlow<Int> = _currentLevel.asStateFlow()
    
    init {
        loadCurrentLevel()
    }
    
    private fun loadCurrentLevel() {
        viewModelScope.launch {
            val level = levelProgressRepository.getCurrentLevel()
            _currentLevel.value = level
            android.util.Log.d("MenuViewModel", "Current level loaded: $level")
        }
    }
    
    fun resetProgress() {
        viewModelScope.launch {
            levelProgressRepository.clearAllProgress()
            _currentLevel.value = 1
        }
    }
}
