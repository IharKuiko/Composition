package by.kitech.composition.domain.repository

import by.kitech.composition.domain.entity.GameSettings
import by.kitech.composition.domain.entity.Level
import by.kitech.composition.domain.entity.Question

interface GameRepository {

    fun generateQuestion(
        maxSumValue: Int,
        countOfOptions: Int
    ): Question

    fun getGameSettings(level: Level): GameSettings
}