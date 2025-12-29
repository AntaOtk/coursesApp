package com.example.home.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.home.domain.SearchUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel(searchUseCase: SearchUseCase): ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "This is home Fragment"
    }
    val courses: LiveData<List<Course>> = _text

    private var searchJob: Job? = null

    fun searchCourses(query: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(300)

        }
    }

    override fun onCleared() {
        super.onCleared()
        searchJob?.cancel()
    }
}
