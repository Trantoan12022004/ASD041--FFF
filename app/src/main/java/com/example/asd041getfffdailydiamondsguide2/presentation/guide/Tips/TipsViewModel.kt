package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Tips

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.asd041getfffdailydiamondsguide2.data.repository.CategoryRepository
import com.example.asd041getfffdailydiamondsguide2.domain.model.Tips
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class TipsViewModel (application: Application) : AndroidViewModel(application) {
    private val repository = CategoryRepository(application)
    private val _tips = MutableStateFlow<List<Tips>>(emptyList())
    val tips: StateFlow<List<Tips>> = _tips.asStateFlow()


    init {
        loadtipsList()
    }

    private fun loadtipsList() {
        _tips.value = repository.getTipsTricks()
    }

    fun getTipById(id: String): Tips? {
        return _tips.value.find { it.id == id }
    }
}