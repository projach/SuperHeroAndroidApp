package com.plum.superheroapp.ui.heroList

import com.plum.superheroapp.domain.model.SuperHeroModel

sealed interface SuperHeroListUiState {
    data object Loading : SuperHeroListUiState
    data class ShowHeroes(val heroesModel: List<SuperHeroModel>): SuperHeroListUiState
}