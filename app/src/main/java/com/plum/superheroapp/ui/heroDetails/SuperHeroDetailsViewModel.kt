package com.plum.superheroapp.ui.heroDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.usecases.DeleteSquadSuperHeroUseCase
import com.plum.superheroapp.domain.usecases.GetIsSuperHeroInSquadUseCase
import com.plum.superheroapp.domain.usecases.SetSquadSuperHeroUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SuperHeroDetailsViewModel @Inject constructor(
    private val getIsSuperHeroInSquadUseCase: GetIsSuperHeroInSquadUseCase,
    private val setSquadSuperHeroUseCase: SetSquadSuperHeroUseCase,
    private val deleteSquadSuperHeroUseCase: DeleteSquadSuperHeroUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(SuperHeroDetailsUiState())
    val uiState: StateFlow<SuperHeroDetailsUiState> get() = _uiState.asStateFlow()

    fun getIsSuperHeroInSquad(superHero: SuperHeroModel) {
        viewModelScope.launch {
            _uiState.value =
                _uiState.value.copy(
                    isHeroOnSquad = getIsSuperHeroInSquadUseCase.invoke(superHero.id),
                    superHero = superHero
                )
        }
    }

    fun onSquadButtonPress() {
        viewModelScope.launch {
            if (_uiState.value.isHeroOnSquad) {
//                deleteSquadSuperHeroUseCase.invoke(superHero.id)
                _uiState.value =
                    _uiState.value.copy(isConfirmationNeeded = true)
            } else {
                setSquadSuperHeroUseCase.invoke(uiState.value.superHero)
                _uiState.value =
                    _uiState.value.copy(isHeroOnSquad = true)
            }
        }
    }

    fun onConfirmation(isConfirmed: Boolean) {
        if (!isConfirmed) {
            _uiState.value =
                _uiState.value.copy(isConfirmationNeeded = false)
            return
        }
        viewModelScope.launch {
            deleteSquadSuperHeroUseCase.invoke(uiState.value.superHero.id)
            _uiState.value =
                SuperHeroDetailsUiState(isHeroOnSquad = false, isConfirmationNeeded = false)
        }
    }
}