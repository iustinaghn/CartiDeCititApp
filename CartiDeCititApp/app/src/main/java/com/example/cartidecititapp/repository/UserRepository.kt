package com.example.cartidecititapp.repository

import com.example.cartidecititapp.data.UserDao
import com.example.cartidecititapp.model.User

class UserRepository(private val userDao: UserDao) {

    suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }

    suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)
    }
}
