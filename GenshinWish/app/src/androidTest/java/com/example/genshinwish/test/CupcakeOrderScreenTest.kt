package com.example.genshinwish.test

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.example.genshinwish.R
import com.example.genshinwish.ui.SelectOptionScreen
import org.junit.Rule
import org.junit.Test

class CupcakeOrderScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    fun selectOptionScreen_verifyContent() {
        // Дано: список баннеров и цена
        val banners = listOf("Character Event Wish", "Weapon Event Wish", "Standard Wish")
        val subtotal = "1600"

        // Когда: загружаем экран выбора
        composeTestRule.setContent {
            SelectOptionScreen(subtotal = subtotal, options = banners)
        }

        // Тогда: все баннеры видны на экране
        banners.forEach { banner ->
            composeTestRule.onNodeWithText(banner).assertIsDisplayed()
        }

        // И цена отображается корректно (используем строку subtotal_price)
        composeTestRule.onNodeWithText(
            composeTestRule.activity.getString(
                R.string.subtotal_price,
                subtotal
            )
        ).assertIsDisplayed()

        // И кнопка "Next" (Далее) пока недоступна (заблокирована)
        composeTestRule.onNodeWithStringId(R.string.next).assertIsNotEnabled()
    }
}