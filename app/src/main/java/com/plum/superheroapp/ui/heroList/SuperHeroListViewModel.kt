package com.plum.superheroapp.ui.heroList

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plum.superheroapp.BuildConfig
import com.plum.superheroapp.domain.usecases.GetSuperHeroesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SuperHeroListViewModel @Inject constructor(
    private val getSuperHeroesUseCase: GetSuperHeroesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<SuperHeroListUiState>(SuperHeroListUiState.Loading)
    val uiState: StateFlow<SuperHeroListUiState> get() = _uiState.asStateFlow()

    init {
        loadHeroes()
    }

    fun loadHeroes(){
        viewModelScope.launch {
            val superHeroes = getSuperHeroesUseCase.invoke(
                privateApiKey = BuildConfig.PRIVATE_API_KEY,
                publicApiKey = BuildConfig.PUBLIC_API_KEY,
                limit = 100
            )
            Log.d("heroes", "super heroes ${superHeroes.superHero}")
            _uiState.value = SuperHeroListUiState.ShowHeroes(heroesModel = superHeroes.superHero)
        }
    }

 }