package com.silapage.admin.data

data class AdminSession(
    val username: String,
)

interface AuthRepository {
    suspend fun login(username: String, password: String): Result<AdminSession>
}

