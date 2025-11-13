package com.example.nycschools.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.domain.usecase.SchoolsDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class SchoolsDetailsViewModel @Inject constructor(
    private val schoolsDetailsUseCase: SchoolsDetailsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<SchoolsDetailsData>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    init {
        fetchSchoolsDetails()
    }

    fun fetchSchoolsDetails() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val schoolsDetailsData: List<SchoolsDetailsData> = schoolsDetailsUseCase()
                _uiState.value = UiState.Success(schoolsDetailsData)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown")
            }
        }
    }
}