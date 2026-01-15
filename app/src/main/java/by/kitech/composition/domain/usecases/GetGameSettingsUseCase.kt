package by.kitech.composition.domain.usecases

import by.kitech.composition.domain.entity.GameSettings
import by.kitech.composition.domain.entity.Level
import by.kitech.composition.domain.repository.GameRepository

class GetGameSettingsUseCase(
    private val repository: GameRepository
) {
    operator fun invoke(level: Level): GameSettings {
        return repository.getGameSettings(level)
    }
}