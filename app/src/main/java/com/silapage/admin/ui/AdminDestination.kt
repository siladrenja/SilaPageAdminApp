package com.silapage.admin.ui

sealed class AdminDestination(val route: String) {
    data object Login : AdminDestination("login")
    data object Overview : AdminDestination("overview")
}

