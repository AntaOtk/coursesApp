package com.example.home.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.home.domain.SearchUseCase
import com.example.home.domain.model.Course
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel(private val searchUseCase: SearchUseCase) : ViewModel() {

    private val _courses = MutableLiveData<List<Course>>().apply {
        listOf<Course>()
    }
    val courses: LiveData<List<Course>> = _courses

    private var searchJob: Job? = null

    fun searchCourses(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)

        }
    }

    fun setFavorite() {
    }

    fun navigateToDetails() {
    }

    override fun onCleared() {
        super.onCleared()
        searchJob?.cancel()
    }
}
