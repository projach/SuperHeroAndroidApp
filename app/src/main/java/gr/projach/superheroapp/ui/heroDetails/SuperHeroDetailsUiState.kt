package gr.projach.superheroapp.ui.heroDetails

import gr.projach.superheroapp.domain.model.SuperHeroModel

data class SuperHeroDetailsUiState(
    val isHeroOnSquad: Boolean = false,
    val isConfirmationNeeded: Boolean = false,
    val superHero: SuperHeroModel = SuperHeroModel(),
    val hasError: Boolean = false
)