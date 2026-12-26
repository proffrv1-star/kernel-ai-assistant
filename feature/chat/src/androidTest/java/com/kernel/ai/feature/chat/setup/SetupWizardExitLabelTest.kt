package com.kernel.ai.feature.chat.setup

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.kernel.ai.core.inference.setup.SetupStep
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

/** The first setup step labels its leave button Exit, not Back (#2190); later steps keep Back. */
class SetupWizardExitLabelTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun firstStepLabelsTheLeaveButtonExitNotBack() {
        setStep(SetupStep.HOW_IT_WORKS)

        composeRule.onNodeWithText("Выйти").assertIsDisplayed()
        composeRule.onAllNodesWithText("Назад").assertCountEquals(0)
    }

    @Test
    fun laterStepsKeepBack() {
        setStep(SetupStep.VOICE)

        composeRule.onNodeWithText("Назад").assertIsDisplayed()
        composeRule.onAllNodesWithText("Выйти").assertCountEquals(0)
    }

    @Test
    fun exitOnTheFirstStepLeavesSetup() {
        var exits = 0
        setStep(SetupStep.HOW_IT_WORKS, onBack = { exits++ })

        composeRule.onNodeWithText("Выйти").performClick()

        assertEquals(1, exits)
    }

    @Test
    fun welcomeIsInRussian() {
        setStep(SetupStep.HOW_IT_WORKS)
        composeRule.onNodeWithContentDescription("Шаг 1 из 4").assertIsDisplayed()
        composeRule.onNodeWithText("Добро пожаловать в VIER").assertIsDisplayed()
    }

    @Test
    fun voiceIsInRussian() {
        setStep(SetupStep.VOICE)
        composeRule.onNodeWithContentDescription("Шаг 2 из 4").assertIsDisplayed()
        composeRule.onNodeWithText("Как VIER будет вас слушать и отвечать?").assertIsDisplayed()
        composeRule.onNodeWithText("Продолжить").assertIsDisplayed()
    }

    @Test
    fun downloadIsInRussian() {
        setStep(SetupStep.DOWNLOAD)
        composeRule.onNodeWithContentDescription("Шаг 3 из 4").assertIsDisplayed()
        composeRule.onNodeWithText("Загрузка моделей VIER").assertIsDisplayed()
    }

    @Test
    fun personalizationIsInRussian() {
        setStep(SetupStep.MAKE_JANDAL_YOURS)
        composeRule.onNodeWithContentDescription("Шаг 4 из 4").assertIsDisplayed()
        composeRule.onNodeWithText("Настройте VIER под себя").assertIsDisplayed()
        composeRule.onNodeWithText("Завершить").assertIsDisplayed()
    }

    private fun setStep(step: SetupStep, onBack: () -> Unit = {}) {
        composeRule.setContent {
            SetupWizardContent(
                state = SetupWizardUiState(loaded = true, step = step, termsAccepted = true),
                onInputSelected = {},
                onOutputSelected = {},
                onChoiceSelected = {},
                makeYours = MakeYoursActions(),
                onPrimary = {},
                onBack = onBack,
                onSkip = {},
            )
        }
    }
}
