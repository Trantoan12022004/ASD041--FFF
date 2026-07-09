package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Emotes

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.asd041getfffdailydiamondsguide2.data.repository.CategoryRepository
import com.example.asd041getfffdailydiamondsguide2.domain.model.Emotes
import com.example.asd041getfffdailydiamondsguide2.domain.model.Rank
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class EmotesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CategoryRepository(application)

    private val _emotes = MutableStateFlow<List<Emotes>>(emptyList())
    val emotes: StateFlow<List<Emotes>> = _emotes.asStateFlow()

    private val _rank = MutableStateFlow<List<Rank>>(emptyList())
    val rank: StateFlow<List<Rank>> = _rank.asStateFlow()

    private val _isClaimed = MutableStateFlow(false)
    val isClaimed: StateFlow<Boolean> = _isClaimed.asStateFlow()

    init {
        loadEmotes()
        loadRank()
    }

    private fun loadEmotes() {
        _emotes.value = repository.getEmotes()
    }

    private fun loadRank() {
        _rank.value = repository.getRanks()
    }

    fun setClaimed(claimed: Boolean) {
        _isClaimed.value = claimed
    }

    fun getEmoteById(id: String?): Emotes? {
        return _emotes.value.find { it.id == id }
    }

    fun getRankById(id: String?): Rank? {
        return _rank.value.find { it.id == id }
    }
}