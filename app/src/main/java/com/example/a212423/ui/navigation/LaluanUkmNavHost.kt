package com.example.a212423.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a212423.ui.screens.FareCalculatorScreen
import com.example.a212423.ui.screens.HomeScreen
import com.example.a212423.ui.screens.PlannerScreen
import com.example.a212423.ui.screens.RouteDetailScreen
import com.example.a212423.ui.screens.TicketSummaryScreen
import com.example.a212423.ui.viewmodel.TransitViewModel

/**
 * Project 1 Enum with 5 Distinct Screens
 */
enum class LaluanUkmScreen(val title: String) {
    HOME(title = "LaluanUKM - SDG 11 Home"),
    PLANNER(title = "1. Route & Trip Form"),
    CALCULATOR(title = "2. Fare & CO2 Processing"),
    ROUTE_DETAIL(title = "3. Campus Route Details"),
    SUMMARY(title = "4. Booked Passes Summary List")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LaluanUkmAppBar(
    currentScreen: LaluanUkmScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(currentScreen.title) },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}

@Composable
fun LaluanUkmApp(
    viewModel: TransitViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: LaluanUkmScreen.HOME.name
    val currentScreen = LaluanUkmScreen.entries.find { it.name == currentRoute } ?: LaluanUkmScreen.HOME
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            LaluanUkmAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = LaluanUkmScreen.HOME.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Screen 1: Home Menu
            composable(route = LaluanUkmScreen.HOME.name) {
                HomeScreen(
                    uiState = uiState,
                    onNavigateToPlanner = { navController.navigate(LaluanUkmScreen.PLANNER.name) },
                    onNavigateToCalculator = { navController.navigate(LaluanUkmScreen.CALCULATOR.name) },
                    onNavigateToDetail = { navController.navigate(LaluanUkmScreen.ROUTE_DETAIL.name) },
                    onNavigateToSummary = { navController.navigate(LaluanUkmScreen.SUMMARY.name) }
                )
            }

            // Screen 2: Form Input
            composable(route = LaluanUkmScreen.PLANNER.name) {
                PlannerScreen(
                    viewModel = viewModel,
                    uiState = uiState,
                    onNavigateToCalculator = { navController.navigate(LaluanUkmScreen.CALCULATOR.name) }
                )
            }

            // Screen 3: Calculation & Processing
            composable(route = LaluanUkmScreen.CALCULATOR.name) {
                FareCalculatorScreen(
                    uiState = uiState,
                    onNavigateToDetail = { navController.navigate(LaluanUkmScreen.ROUTE_DETAIL.name) },
                    onNavigateToSummary = { navController.navigate(LaluanUkmScreen.SUMMARY.name) }
                )
            }

            // Screen 4: Item Detail / Profile
            composable(route = LaluanUkmScreen.ROUTE_DETAIL.name) {
                RouteDetailScreen(
                    onNavigateToPlanner = { navController.navigate(LaluanUkmScreen.PLANNER.name) },
                    onNavigateToSummary = { navController.navigate(LaluanUkmScreen.SUMMARY.name) }
                )
            }

            // Screen 5: Summary List
            composable(route = LaluanUkmScreen.SUMMARY.name) {
                TicketSummaryScreen(
                    viewModel = viewModel,
                    uiState = uiState,
                    onNavigateToHome = {
                        navController.popBackStack(LaluanUkmScreen.HOME.name, inclusive = false)
                    },
                    onNavigateToPlanner = { navController.navigate(LaluanUkmScreen.PLANNER.name) }
                )
            }
        }
    }
}
