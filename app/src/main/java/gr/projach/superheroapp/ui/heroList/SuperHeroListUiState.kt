package gr.projach.superheroapp.ui.heroList

import gr.projach.superheroapp.domain.model.SuperHeroModel

data class SuperHeroListUiState(
    val isLoading: Boolean = false,
    val heroesList: List<SuperHeroModel> = emptyList(),
    val squadList: List<SuperHeroModel> = emptyList(),
    val error: ErrorType = ErrorType.NONE
)

enum class ErrorType {
    NONE,
    SQUAD,
    CHARACTERS;

    val hasError: Boolean get() = this == SQUAD || this == CHARACTERS
}