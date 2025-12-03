package com.example.num8_9

import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

class MyTest {

    @get:Rule
    var composeTestRule = createComposeRule()



    @Test
    fun test_1(){
        composeTestRule.setContent {
            WaterTracker()
        }
        composeTestRule.onNodeWithTag("water_button").run {
            assertExists()
            performClick()
        }
        composeTestRule.onNodeWithTag("rez_water_button").assertTextContains("250")
    }

    @Test
    fun test_2(){
        composeTestRule.setContent {
            WaterTracker()
        }
        composeTestRule.onNodeWithTag("complete_button").run {
            assertExists()
            performClick()
        }
        composeTestRule.onNodeWithTag("rez_complete_button").assertTextContains("Ты пил воду 0 дней подряд!")
    }

    @Test
    fun test_3(){
        composeTestRule.setContent {
            WaterTracker()
        }
        composeTestRule.onNodeWithTag("water_button").run {
            assertExists()
            performClick()
            performClick()
            performClick()
            performClick()
            performClick()
            performClick()
        }
        composeTestRule.onNodeWithTag("complete_button").run {
            assertExists()
            performClick()
        }

        composeTestRule.onNodeWithTag("rez_complete_button").assertTextContains("Ты пил воду 1 дней подряд!")
        composeTestRule.onNodeWithTag("rez_water_button").assertTextContains("0")
    }
}