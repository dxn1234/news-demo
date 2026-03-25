package com.example.demo.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demo.utils.UiState
import com.example.demo.data.model.NewsItem
import com.example.demo.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repo = NewsRepository()

    private val _state = MutableLiveData<UiState<List<NewsItem>>>()
    val state: LiveData<UiState<List<NewsItem>>> = _state

    fun fetchNews() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val data = repo.getNews().items
                _state.value = UiState.Success(data)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Something went wrong")
            }
        }
    }
}