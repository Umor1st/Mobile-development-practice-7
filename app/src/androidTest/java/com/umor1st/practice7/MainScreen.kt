package com.umor1st.practice7

import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import io.github.kakaocup.compose.node.element.ComposeScreen
import io.github.kakaocup.compose.node.element.KNode

class MainScreen(semanticsProvider: SemanticsNodeInteractionsProvider) :
    ComposeScreen<MainScreen>(semanticsProvider) {

    val nameInput = KNode(semanticsProvider) { hasTestTag("name_input") }
    val greetButton = KNode(semanticsProvider) { hasTestTag("greet_button") }
    val greetingText = KNode(semanticsProvider) { hasTestTag("greeting_text") }
    val resetButton = KNode(semanticsProvider) { hasTestTag("reset_button") }
}