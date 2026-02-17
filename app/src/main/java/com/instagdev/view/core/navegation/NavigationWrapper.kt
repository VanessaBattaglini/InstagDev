package com.instagdev.view.core.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.instagdev.view.auth.login.LoginScreen
import com.instagdev.view.auth.register.RegisterScreen

@Composable
fun NavigationWrapper() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination =Login) {
        composable<Login>{
            LoginScreen(navigateToRegister = { navController.navigate(Register)})
        }
        composable<Register>{
            RegisterScreen(navigateBack = { navController.popBackStack() })
        }
    }
}