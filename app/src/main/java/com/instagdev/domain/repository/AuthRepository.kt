package com.instagdev.domain.repository

import com.instagdev.domain.entity.UserEntity

interface AuthRepository {
    suspend fun doLogin(user: String, password: String): List<UserEntity>

}