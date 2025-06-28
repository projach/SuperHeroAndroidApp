package com.plum.superheroapp.ui.heroList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plum.superheroapp.BuildConfig
import com.plum.superheroapp.domain.usecases.GetSquadSuperHeroesUseCase
import com.plum.superheroapp.domain.usecases.GetSuperHeroesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SuperHeroListViewModel @Inject constructor(
    private val getSuperHeroesUseCase: GetSuperHeroesUseCase,
    private val getSquadSuperHeroesUseCase: GetSquadSuperHeroesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(SuperHeroListUiState())
    val uiState: StateFlow<SuperHeroListUiState> get() = _uiState.asStateFlow()

    private var currentOffset = 100

    init {
        loadScreen()
    }

    fun loadScreen() {
        viewModelScope.launch {
            _uiState.value = SuperHeroListUiState(
                isLoading = true
            )

            val superHeroes = getSuperHeroesUseCase.invoke(
                privateApiKey = BuildConfig.PRIVATE_API_KEY,
                publicApiKey = BuildConfig.PUBLIC_API_KEY,
                limit = MAX_CHARACTERS,
                offset = currentOffset
            )
            currentOffset += OFFSET_STEP

            val squadSuperHeroes = getSquadSuperHeroesUseCase.invoke()

            _uiState.value = SuperHeroListUiState(
                isLoading = false,
                heroesList = superHeroes,
                squadList = squadSuperHeroes
            )
        }
    }

    fun refreshSquad() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                squadList = getSquadSuperHeroesUseCase.invoke()
            )
        }
    }

    fun refreshCharacters() {
        _uiState.value = _uiState.value.copy(
            isLoading = true
        )
        viewModelScope.launch {
            val superHeroes = getSuperHeroesUseCase.invoke(
                privateApiKey = BuildConfig.PRIVATE_API_KEY,
                publicApiKey = BuildConfig.PUBLIC_API_KEY,
                limit = MAX_CHARACTERS,
                offset = currentOffset
            )
            currentOffset += OFFSET_STEP
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                heroesList = superHeroes
            )
        }
    }

    companion object{
        private const val OFFSET_STEP = 100
        private const val MAX_CHARACTERS = 100
    }
}