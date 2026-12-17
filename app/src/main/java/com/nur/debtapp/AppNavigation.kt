package com.nur.debtapp

import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
object MainPage

@Serializable
object AddPage

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val factory = DebtViewModel.Factory(dao = DebtDatabase.getInstance(context).debtDao())
    val viewModel: DebtViewModel = viewModel(
        factory = factory
    )
    val debtList by viewModel.debtList.collectAsStateWithLifecycle()
    NavHost(
        navController,
        MainPage
    ) {
        composable <MainPage>{
            MainPage(
                viewModel = viewModel,
                onAddClick = {
                navController.navigate(AddPage)
            })
        }
        composable <AddPage>{
            AddDebt(
                viewModel = viewModel,
                onBackClick = {
                navController.popBackStack()
            })
        }
    }
}