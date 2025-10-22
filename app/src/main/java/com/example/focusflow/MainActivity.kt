package com.example.focusflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.focusflow.ui.AddHabitScreen
import com.example.focusflow.ui.DashboardScreen
import com.example.focusflow.ui.SettingsScreen
import com.example.focusflow.ui.StatisticsScreen
import com.example.focusflow.ui.theme.FocusFlowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FocusFlowTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    FocusFlowApp()
                }
            }
        }
    }
}

@Composable
fun FocusFlowApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "dashboard") {
        composable("dashboard") { DashboardScreen(navController) }
        composable("addHabit") { AddHabitScreen(navController) }
        composable("statistics") { StatisticsScreen(navController) }
        composable("settings") { SettingsScreen(navController) }
    }
}
