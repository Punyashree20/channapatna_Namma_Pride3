package com.example.channapatnanammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.channapatnanammapride.ui.viewmodel.MainViewModel
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

sealed class Screen(val route: String, val titleKey: String, val icon: ImageVector) {
    object Welcome : Screen("welcome", "welcome_title", Icons.Default.Home)
    object VerifyToy : Screen("verify_toy", "verify_toy", Icons.Default.QrCodeScanner)
    object HowItsMade : Screen("how_its_made", "how_its_made", Icons.AutoMirrored.Filled.MenuBook)
    object MeetMaker : Screen("meet_maker", "meet_maker", Icons.Default.Map)
    object Catalog : Screen("catalog", "catalog", Icons.Default.Storefront)
    object Orders : Screen("orders", "orders", Icons.Default.Inventory2)
    object Feedback : Screen("feedback", "feedback", Icons.Default.ChatBubbleOutline)
    object ForgotPassword : Screen("forgot_password", "reset_password", Icons.Default.LockReset)
    object Scanner : Screen("scanner", "scan_qr", Icons.Default.QrCodeScanner)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    val context = LocalContext.current
    var currentLanguage by remember { mutableStateOf(AppLanguage.KANNADA) } // Default to Kannada to match images
    var loggedInUser by remember { mutableStateOf("GUEST") }
    val navController = rememberNavController()
    val viewModel: MainViewModel = viewModel()
    
    val items = listOf(
        Screen.VerifyToy,
        Screen.HowItsMade,
        Screen.MeetMaker,
        Screen.Catalog,
        Screen.Orders,
        Screen.Feedback
    )

    Scaffold(
        containerColor = SoftCream,
        topBar = {
            Column {
                Spacer(Modifier.height(32.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .background(DarkNavy, RoundedCornerShape(32.dp))
                        .padding(horizontal = 24.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        Translations.get("app_title", currentLanguage),
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 1.sp
                    )
                    Spacer(Modifier.weight(1f))
                    // Scanner Button
                    IconButton(
                        onClick = { navController.navigate(Screen.Scanner.route) },
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.15f), CircleShape)
                            .size(36.dp)
                    ) {
                        Icon(Icons.Default.QrCodeScanner, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                    // Profile Button
                    IconButton(
                        onClick = { navController.navigate(Screen.Orders.route) },
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .background(Color.White.copy(alpha = 0.15f), CircleShape)
                            .size(36.dp)
                    ) {
                        Icon(Icons.Default.Person, null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Row(
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(20.dp))
                            .clickable {
                                currentLanguage = if (currentLanguage == AppLanguage.ENGLISH) 
                                    AppLanguage.KANNADA else AppLanguage.ENGLISH
                            }
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Language, null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if (currentLanguage == AppLanguage.KANNADA) "EN" else "KN",
                            color = Color.White, 
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        },
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route
            if (currentRoute != Screen.Welcome.route) {
                CustomBottomNavigation(navController, items, currentLanguage)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Welcome.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Welcome.route) {
                WelcomeScreen(
                    lang = currentLanguage,
                    onNavigateToMain = { username ->
                        loggedInUser = username
                        navController.navigate(Screen.VerifyToy.route) {
                            popUpTo(Screen.Welcome.route) { inclusive = true }
                        }
                    },
                    onNavigateToForgotPassword = {
                        navController.navigate(Screen.ForgotPassword.route)
                    }
                )
            }
            composable(Screen.ForgotPassword.route) {
                ForgotPasswordScreen(currentLanguage) {
                    navController.popBackStack()
                }
            }
            composable(Screen.VerifyToy.route) { VerifyToyScreen(loggedInUser, currentLanguage) }
            composable(Screen.HowItsMade.route) { 
                HowItsMadeScreen(currentLanguage) {
                    navController.navigate(Screen.MeetMaker.route)
                }
            }
            composable(Screen.MeetMaker.route) { 
                MeetMakerScreen(currentLanguage, viewModel) {
                    navController.navigate(Screen.Scanner.route)
                }
            }
            composable(Screen.Catalog.route) { 
                CatalogScreen(currentLanguage, viewModel) {
                    navController.navigate(Screen.Scanner.route)
                }
            }
            composable(Screen.Orders.route) { OrdersScreen(loggedInUser, currentLanguage, viewModel) }
            composable(Screen.Feedback.route) { FeedbackScreen(currentLanguage) }
            composable(Screen.Scanner.route) { ScannerScreen(currentLanguage) }
        }
    }
}

@Composable
fun CustomBottomNavigation(navController: NavHostController, items: List<Screen>, lang: AppLanguage) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 2.dp, color = NeoBlack),
        color = Color.White
    ) {
        Row(
            modifier = Modifier
                .navigationBarsPadding()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            items.forEach { screen ->
                val isSelected = currentRoute == screen.route
                Column(
                    modifier = Modifier
                        .clickable {
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                            }
                        }
                        .padding(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .then(
                                if (isSelected) Modifier.border(2.dp, NeoPink, CircleShape)
                                else Modifier
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            screen.icon,
                            null,
                            tint = if (isSelected) NeoPink else NeoGray,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Text(
                        Translations.get(screen.titleKey, lang),
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                        color = if (isSelected) NeoPink else NeoGray
                    )
                }
            }
        }
    }
}
