package com.example.viikkotehtava1

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.viikkotehtava1.view.HomeScreen
import com.example.viikkotehtava1.view.CalendarScreen
import com.example.viikkotehtava1.view.SettingsScreen
import com.example.viikkotehtava1.navigation.*
import com.example.viikkotehtava1.viewmodel.TaskViewModel
import kotlin.getValue
import com.example.viikkotehtava1.data.local.AppDatabase
import com.example.viikkotehtava1.data.repository.TaskRepository
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    private val database by lazy {
        AppDatabase.getDatabase(applicationContext)
    }

    private val repository by lazy {
        TaskRepository(database.taskDao())
    }

    private val viewModel: TaskViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return TaskViewModel(repository) as T
            }
        }
    }

    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = ROUTE_HOME
                ) {
                    composable(ROUTE_HOME) {
                        HomeScreen(
                            modifier = Modifier,
                            viewModel = viewModel,
                            onNavigateCalendar = { navController.navigate(ROUTE_CALENDAR) },
                            onNavigateSettings = { navController.navigate(ROUTE_SETTINGS) }
                        )
                    }
                    composable(ROUTE_CALENDAR) {
                        CalendarScreen(
                            modifier = Modifier,
                            viewModel = viewModel,
                            onNavigateHome = { navController.navigate(ROUTE_HOME) },
                            onNavigateSettings = { navController.navigate(ROUTE_SETTINGS) }
                        )
                    }
                    composable(ROUTE_SETTINGS) {
                        SettingsScreen(
                            modifier = Modifier,
                            viewModel = viewModel,
                            onNavigateCalendar = { navController.navigate(ROUTE_CALENDAR) },
                            onNavigateHome = { navController.navigate(ROUTE_HOME) }
                        )
                    }
                }
            }
        }
    }
