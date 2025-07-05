package gr.projach.superheroapp.ui.heroList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import gr.projach.superheroapp.domain.onError
import gr.projach.superheroapp.domain.onSuccess
import gr.projach.superheroapp.domain.usecases.GetSquadSuperHeroesUseCase
import gr.projach.superheroapp.domain.usecases.GetSuperHeroesUseCase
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

    private var currentOffset = OFFSET_STEP

    init {
        loadScreen()
    }

    fun loadScreen() {
        _uiState.value = _uiState.value.copy(
            isLoading = true
        )

        viewModelScope.launch {
            getSquad()
            getHeroes()
        }
    }

    fun refreshSquad() {
        viewModelScope.launch {
            getSquad()
        }
    }

    fun refreshCharacters() {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            error = ErrorType.NONE
        )
        viewModelScope.launch {
            getHeroes()
        }
    }

    private suspend fun getSquad(){
        getSquadSuperHeroesUseCase.invoke().onSuccess { squadList ->
            if (squadList == null){
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = ErrorType.SQUAD
                )
                return@onSuccess
            }
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                squadList = squadList
            )
        }.onError {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = ErrorType.SQUAD
            )
        }
    }

    private suspend fun getHeroes(){
        getSuperHeroesUseCase.invoke(
            limit = MAX_CHARACTERS,
            offset = currentOffset
        ).onSuccess { heroList ->
            if (heroList.isNullOrEmpty()){
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = ErrorType.CHARACTERS
                )
                return@onSuccess
            }
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                heroesList = heroList
            )
            currentOffset += OFFSET_STEP
        }.onError {
            _uiState.value = _uiState.value.copy(
                isLoading = false,
                error = ErrorType.CHARACTERS
            )
        }
    }

    companion object{
        //should be the same
        private const val OFFSET_STEP = 30
        private const val MAX_CHARACTERS = 30
    }
}