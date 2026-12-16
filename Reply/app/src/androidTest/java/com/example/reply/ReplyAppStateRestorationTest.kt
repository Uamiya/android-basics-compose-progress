package com.example.reply

import androidx.activity.ComponentActivity
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.StateRestorationTester
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test

class ReplyAppStateRestorationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    @Test
    @TestCompactWidth
    fun compactDevice_selectedEmailRetained_afterConfigChange() {
        val stateRestorationTester = StateRestorationTester(composeTestRule)
        stateRestorationTester.setContent { ReplyApp(windowSize = WindowWidthSizeClass.Compact) }

        val email = LocalEmailsDataProvider.allEmails[2]

        composeTestRule.onNodeWithText(email.body).assertIsDisplayed()
        composeTestRule.onNodeWithText(email.subject).performClick()

        composeTestRule.onNodeWithContentDescriptionForStringId(R.string.navigation_back).assertExists()
        composeTestRule.onNodeWithText(email.body).assertExists()

        stateRestorationTester.emulateSavedInstanceStateRestore()

        composeTestRule.onNodeWithContentDescriptionForStringId(R.string.navigation_back).assertExists()
        composeTestRule.onNodeWithText(email.body).assertExists()
    }

    @Test
    @TestExpandedWidth
    fun expandedDevice_selectedEmailRetained_afterConfigChange() {
        val stateRestorationTester = StateRestorationTester(composeTestRule)
        stateRestorationTester.setContent { ReplyApp(windowSize = WindowWidthSizeClass.Expanded) }

        val email = LocalEmailsDataProvider.allEmails[2]

        composeTestRule.onNodeWithText(email.body).assertIsDisplayed()
        composeTestRule.onNodeWithText(email.subject).performClick()

        composeTestRule.onNodeWithTagForStringId(R.string.details_screen)
            .onChildren()
            .assertAny(
                hasText(email.body) or hasAnyDescendant(hasText(email.body)))

        stateRestorationTester.emulateSavedInstanceStateRestore()

        composeTestRule.onNodeWithTagForStringId(R.string.details_screen)
            .onChildren()
            .assertAny(
                hasText(email.body) or hasAnyDescendant(hasText(email.body)))
    }
}