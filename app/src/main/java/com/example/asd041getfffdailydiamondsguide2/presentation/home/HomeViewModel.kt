package com.example.asd041getfffdailydiamondsguide2.presentation.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.asd041getfffdailydiamondsguide2.data.repository.CategoryRepository
import com.example.asd041getfffdailydiamondsguide2.domain.model.GuideCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    // Truyền application context vào repository
    private val repository = CategoryRepository(application)

    private val _categories = MutableStateFlow<List<GuideCategory>>(emptyList())
    val categories: StateFlow<List<GuideCategory>> = _categories.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        _categories.value = repository.getCategories()
    }
}