package com.instagdev.data.repository

import android.util.Log
import com.instagdev.data.datasource.api.ApiServices
import com.instagdev.data.response.toDomain
import com.instagdev.domain.entity.UserEntity
import com.instagdev.domain.repository.AuthRepository
import javax.inject.Inject



class AuthRepositoryImpl @Inject constructor(val api: ApiServices): AuthRepository {

    override suspend fun doLogin(user: String, password: String):List<UserEntity> {
        val response = try {
            api.doLogin()
        } catch(e:Exception){
            Log.i("DOLOGIN ERROR", "$e")
            listOf()
        }
        return response.map{ it.toDomain() }
    }
}