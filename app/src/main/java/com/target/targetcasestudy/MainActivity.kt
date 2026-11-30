package com.target.targetcasestudy

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.core.view.WindowCompat
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.target.targetcasestudy.ui.dealDetail.DealDetailScreen
import com.target.targetcasestudy.ui.dealList.DealListScreen
import com.target.targetcasestudy.ui.theme.TargetTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    WindowCompat.getInsetsController(window, window.decorView).apply {
      isAppearanceLightStatusBars = false  // always white icons on red
    }
    setContent {
      TargetTheme {
        AppNavigation()
      }
    }
  }
}

@Composable
fun AppNavigation() {
  val navController = rememberNavController()

  NavHost(navController = navController, startDestination = "deal_list") {
    composable("deal_list") {
      DealListScreen(
        onDealClick = { dealId ->
          navController.navigate("deal_detail/$dealId")
        }
      )
    }
    composable(
      route = "deal_detail/{dealId}",
      arguments = listOf(navArgument("dealId") { type = NavType.IntType })
    ) { backStackEntry ->
      val dealId = backStackEntry.arguments?.getInt("dealId") ?: 0
      DealDetailScreen(
        dealId = dealId,
        onBackClick = { navController.popBackStack() }
      )
    }
  }
}