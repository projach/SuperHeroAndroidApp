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
): ViewModel() {
    private val _isHeroOnSquad = MutableStateFlow(false)
    val isHeroOnSquad: StateFlow<Boolean> get() = _isHeroOnSquad.asStateFlow()
    private lateinit var superHero: SuperHeroModel

    fun getIsSuperHeroInSquad(superHero: SuperHeroModel){
        this.superHero = superHero
        viewModelScope.launch {
            _isHeroOnSquad.value = getIsSuperHeroInSquadUseCase.invoke(superHero.id)
        }
    }

    fun onSquadButtonPress(){
        viewModelScope.launch {
            if (isHeroOnSquad.value){
                deleteSquadSuperHeroUseCase.invoke(superHero.id)
                _isHeroOnSquad.value = false
            } else {
                setSquadSuperHeroUseCase.invoke(superHero)
                _isHeroOnSquad.value = true
            }
        }

    }
}