package com.target.targetcasestudy

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@HiltAndroidTest
class DealListScreenTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setUp() {
        hiltRule.inject()
    }

    @Test
    fun dealList_showsDeals_afterLoading() {
        // Wait for shimmer to finish (the 2s delay) and deals to appear
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Test TV").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Test TV").assertIsDisplayed()
        composeRule.onNodeWithText("$199.99").assertIsDisplayed()
    }

    @Test
    fun dealList_navigatesToDetail_onItemTap() {
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Test TV").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Test TV").performClick()

        composeRule.waitUntil(timeoutMillis = 10_000) {
            composeRule.onAllNodesWithText("Add to cart").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Add to cart").assertExists()

        // Wait for the deal title to load on the detail screen
        composeRule.waitUntil(timeoutMillis = 5_000) {
            composeRule.onAllNodesWithText("Test TV").fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithText("Test TV").assertExists()
    }

}