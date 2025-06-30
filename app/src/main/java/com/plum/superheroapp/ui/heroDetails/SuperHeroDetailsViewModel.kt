package com.plum.superheroapp.ui.heroDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.plum.superheroapp.domain.model.SuperHeroModel
import com.plum.superheroapp.domain.onError
import com.plum.superheroapp.domain.onSuccess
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
            getIsSuperHeroInSquadUseCase.invoke(superHero.id).onSuccess {
                _uiState.value =
                    _uiState.value.copy(
                        isHeroOnSquad = it?: false,
                        superHero = superHero,
                        hasError = false
                    )
            }.onError {
                _uiState.value =
                    _uiState.value.copy(
                        hasError = true
                    )
            }

        }
    }

    fun onSquadButtonPress() {
        viewModelScope.launch {
            if (_uiState.value.isHeroOnSquad) {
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
            _uiState.value = _uiState.value.copy(
                isHeroOnSquad = false, isConfirmationNeeded = false
            )
        }
    }
}