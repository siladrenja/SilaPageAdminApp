package com.silapage.admin.data

import kotlinx.coroutines.delay

/**
 * Temporary local implementation used while the Android transport is being connected to the
 * existing SilaPage gRPC-Web API. It keeps the screen and navigation flow testable in isolation.
 */
class PreviewAuthRepository : AuthRepository {
    override suspend fun login(username: String, password: String): Result<AdminSession> {
        delay(650)

        return when {
            username.isBlank() -> Result.failure(IllegalArgumentException("Enter your username."))
            password.isBlank() -> Result.failure(IllegalArgumentException("Enter your password."))
            else -> Result.success(AdminSession(username.trim()))
        }
    }
}

