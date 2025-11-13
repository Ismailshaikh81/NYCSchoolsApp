package com.example.nycschools.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nycschools.domain.model.SchoolsDetailsData
import com.example.nycschools.domain.model.SchoolsListData
import com.example.nycschools.domain.usecase.SchoolsListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class SchoolsListViewModel @Inject constructor(
    private val schoolsListUseCase: SchoolsListUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<UiState<List<SchoolsListData>>>(UiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private var schoolsListData: List<SchoolsListData> = emptyList()


    init {
        fetchSchoolsList()
    }

    fun fetchSchoolsList() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                 schoolsListData = schoolsListUseCase()
                _uiState.value = UiState.Success(schoolsListData)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.message ?: "Unknown")
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
        val filtered = if (query.isBlank()) {
            schoolsListData
        } else {
            schoolsListData.filter {
                it.schoolName?.contains(query, ignoreCase = true)!!
            }
        }
        _uiState.value = UiState.Success(filtered)
    }
}

sealed class UiState<out T> {
    data class Success<T>(val data:T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
    object Loading : UiState<Nothing>()

}
