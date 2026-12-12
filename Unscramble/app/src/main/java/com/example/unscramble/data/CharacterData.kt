package com.example.unscramble.data

import androidx.annotation.DrawableRes
import com.example.unscramble.R

// Класс для хранения данных персонажа
data class CharacterEyes(
    @param:DrawableRes val imageRes: Int,
    val name: String
)

// Список твоих персонажей (замени названия картинок на свои!)
val allCharacters = listOf(
    CharacterEyes(R.drawable.zhongli, "Zhongli"),
    CharacterEyes(R.drawable.xiao, "Xiao"),
    CharacterEyes(R.drawable.venti, "Venti"),
    CharacterEyes(R.drawable.my_love, "Wanderer"),
    CharacterEyes(R.drawable.kazuha, "Kazuha"),
    CharacterEyes(R.drawable.kaeya, "Kaeya"),
    CharacterEyes(R.drawable.eather, "Aether"),
    CharacterEyes(R.drawable.chongyun, "Chongyun"),
    CharacterEyes(R.drawable.bennett, "Bennett"),
    CharacterEyes(R.drawable.albedo, "Albedo")
    // добавь остальных, чтобы было хотя бы 10 штук для игры
)

const val SCORE_INCREASE = 20
const val MAX_NO_OF_CHARACTERS = 10