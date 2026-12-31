package com.example.c39b_soniya

import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.c39b_soniya.view.CalculatorActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CalculatorInstrumentedTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<CalculatorActivity>()

    @Test
    fun testCalculatorAddition() {

        composeRule.onNodeWithTag("num1").performTextInput("10")

        composeRule.onNodeWithTag("num2").performTextInput("20")

        composeRule.onNodeWithTag("addButton").performClick()

        composeRule.onNodeWithTag("resultText").assertTextEquals("The sum is: 30")

    }
}
