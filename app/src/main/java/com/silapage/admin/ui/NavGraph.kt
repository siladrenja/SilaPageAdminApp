package com.silapage.admin.ui

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.silapage.admin.data.AuthRepository

fun NavGraphBuilder.loginDestination(
    authRepository: AuthRepository,
    onSignedIn: (String) -> Unit,
) {
    composable(AdminDestination.Login.route) {
        LoginScreen(authRepository = authRepository, onSignedIn = onSignedIn)
    }
}

