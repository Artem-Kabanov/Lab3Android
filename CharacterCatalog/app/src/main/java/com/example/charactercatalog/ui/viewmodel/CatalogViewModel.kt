package com.example.charactercatalog.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.charactercatalog.data.Character
import com.example.charactercatalog.data.MockCharacters
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

class CatalogViewModel : ViewModel() {
    private val allCharacters = MockCharacters.all
    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _favoriteIds = MutableStateFlow(setOf<Int>())
    val favoriteIds: StateFlow<Set<Int>> = _favoriteIds.asStateFlow()

    val filteredCharacters = combine(_query, _favoriteIds) { query, _ ->
        allCharacters.filter {
            it.name.contains(query.trim(), ignoreCase = true) ||
                it.species.contains(query.trim(), ignoreCase = true)
        }
    }

    val favorites = combine(_favoriteIds, _query) { ids, _ ->
        allCharacters.filter { it.id in ids }
    }

    fun updateQuery(query: String) { _query.value = query }
    fun getCharacter(id: Int): Character? = allCharacters.find { it.id == id }
    fun toggleFavorite(id: Int) {
        _favoriteIds.value = _favoriteIds.value.let { current ->
            if (id in current) current - id else current + id
        }
    }

    val count: Int get() = allCharacters.size
}
