package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class MainActivityRobolectricTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun mainActivity_launchesAndOpensHubAndTotpModal() {
        composeRule.waitForIdle()
        composeRule.onNodeWithText("19-20 auto").assertIsDisplayed()
        composeRule.onNodeWithTag("top_hub_button").assertIsDisplayed()
        composeRule.onNodeWithTag("bottom_quick_2fa_pill").assertIsDisplayed()

        // Open Quick Hub
        composeRule.onNodeWithTag("top_hub_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("quick_hub_card").assertIsDisplayed()

        // Open Quick 2FA Modal
        composeRule.onNodeWithTag("hub_quick_2fa_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("modal_totp").assertIsDisplayed()

        // Enter Base32 secret and verify live TOTP code appears
        composeRule.onNodeWithTag("totp_secret_input").performTextInput("JBSWY3DPEHPK3PXP")
        composeRule.waitUntil(timeoutMillis = 3000L) {
            composeRule.onAllNodes(hasTestTag("totp_live_code_text"))
                .fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.onNodeWithTag("totp_live_code_text").assertIsDisplayed()
    }
}
