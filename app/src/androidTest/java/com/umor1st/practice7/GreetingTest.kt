package com.umor1st.practice7

import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.kaspersky.kaspresso.testcases.api.testcase.TestCase
import io.github.kakaocup.compose.node.element.ComposeScreen.Companion.onComposeScreen
import org.junit.Rule
import org.junit.Test

class GreetingTest : TestCase() {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun greetAndReset() = run {

        step("Начальное состояние") {
            onComposeScreen<MainScreen>(composeTestRule) {
                greetButton.assertIsNotEnabled()
                resetButton.assertIsNotEnabled()
                greetingText.assertDoesNotExist()
            }
        }

        step("Ввод имени") {
            onComposeScreen<MainScreen>(composeTestRule) {
                nameInput.performTextInput("Кирилл")
                greetButton.assertIsEnabled()
            }
        }

        step("Нажатие «Поздороваться»") {
            onComposeScreen<MainScreen>(composeTestRule) {
                greetButton.performClick()
                greetingText {
                    assertIsDisplayed()
                    assertTextEquals("Здравствуйте, Кирилл!")
                }
                resetButton.assertIsEnabled()
            }
        }

        step("Нажатие «Сбросить»") {
            onComposeScreen<MainScreen>(composeTestRule) {
                resetButton.performClick()
                greetingText.assertDoesNotExist()
                nameInput.assert(hasText("Кирилл").not())
                greetButton.assertIsNotEnabled()
                resetButton.assertIsNotEnabled()
            }
        }
    }
}