package com.silapage.admin.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.silapage.admin.data.AuthRepository

@Composable
fun SilaPageAdminApp(authRepository: AuthRepository) {
    val navController = rememberNavController()
    var signedInUsername by rememberSaveable { mutableStateOf<String?>(null) }

    NavHost(
        navController = navController,
        startDestination = AdminDestination.Login.route,
    ) {
        loginDestination(
            authRepository = authRepository,
            onSignedIn = { username ->
                signedInUsername = username
                navController.navigate(AdminDestination.Overview.route) {
                    popUpTo(AdminDestination.Login.route) { inclusive = true }
                }
            },
        )
        overviewDestination(
            username = signedInUsername.orEmpty(),
            onSignOut = {
                signedInUsername = null
                navController.navigate(AdminDestination.Login.route) {
                    popUpTo(AdminDestination.Overview.route) { inclusive = true }
                }
            },
        )
    }
}

