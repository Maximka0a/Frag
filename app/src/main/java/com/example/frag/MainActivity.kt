package com.example.frag

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.frag.ui.theme.FragTheme
import com.example.frag.ui.theme.detail.MatchDetailScreen
import com.example.frag.ui.theme.matches.MatchesScreen
import com.example.frag.ui.theme.matches.MatchesUiState
import com.example.frag.ui.theme.matches.MatchesViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FragTheme {
                val vm: MatchesViewModel = hiltViewModel()
                val uiState by vm.uiState.collectAsStateWithLifecycle()
                var selectedMatchId by rememberSaveable { mutableStateOf<Long?>(null) }

                val selectedMatch = (uiState as? MatchesUiState.Success)?.matches
                    ?.find { it.id == selectedMatchId }

                if (selectedMatch != null) {
                    MatchDetailScreen(
                        match = selectedMatch,
                        onBack = { selectedMatchId = null },
                        modifier = Modifier
                    )
                } else {
                    MatchesScreen(
                        uiState = uiState,
                        onRetry = { vm.refresh() },
                        onCardClick = { id -> selectedMatchId = id },
                        modifier = Modifier
                    )
                }
            }
        }
    }
}