package com.latihan.dasarjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.latihan.dasarjetpackcompose.ui.theme.DasarJetpackComposeTheme

enum class Screen {
    MAIN_MENU,
    RUNTUNAN,
    PEMILIHAN,
    PENGULANGAN
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DasarJetpackComposeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    DasarJetpackComposeApp()
                }
            }
        }
    }
}

@Composable
fun DasarJetpackComposeApp() {
    var currentScreen by rememberSaveable { mutableStateOf(Screen.MAIN_MENU) }

    if (currentScreen != Screen.MAIN_MENU) {
        BackHandler {
            currentScreen = Screen.MAIN_MENU
        }
    }

    when (currentScreen) {
        Screen.MAIN_MENU -> {
            MainMenuScreen(
                onNavigateToRuntunan = { currentScreen = Screen.RUNTUNAN },
                onNavigateToPemilihan = { currentScreen = Screen.PEMILIHAN },
                onNavigateToPengulangan = { currentScreen = Screen.PENGULANGAN }
            )
        }

        Screen.RUNTUNAN -> {
            RuntunanScreen(
                onNavigateBack = { currentScreen = Screen.MAIN_MENU }
            )
        }

        Screen.PEMILIHAN -> {
            PemilihanScreen(
                onNavigateBack = { currentScreen = Screen.MAIN_MENU }
            )
        }

        Screen.PENGULANGAN -> {
            PengulanganScreen(
                onNavigateBack = { currentScreen = Screen.MAIN_MENU }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DasarJetpackComposeAppPreview() {
    DasarJetpackComposeTheme {
        DasarJetpackComposeApp()
    }
}
