package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.PreferencesRepository
import com.example.data.VaultDatabase
import com.example.data.VaultRepository
import com.example.ui.KeyGuardDashboardScreen
import com.example.ui.KeyGuardViewModel
import com.example.ui.theme.KeyGuardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = VaultDatabase.getInstance(applicationContext)
        val preferencesRepository = PreferencesRepository(applicationContext)
        val vaultRepository = VaultRepository(
            vaultDao = database.vaultDao(),
            preferencesRepository = preferencesRepository,
        )

        setContent {
            val viewModel: KeyGuardViewModel = viewModel(
                factory = KeyGuardViewModel.Factory(vaultRepository),
            )
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            KeyGuardTheme(lightBackdrop = uiState.preferences.lightBackdrop) {
                KeyGuardDashboardScreen(
                    state = uiState,
                    viewModel = viewModel,
                )
            }
        }
    }
}
