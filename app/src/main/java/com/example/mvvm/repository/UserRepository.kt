package com.example.mvvm.repository

import com.example.mvvm.model.User

class UserRepository {
    fun getUsers() : List<User>{
        return listOf(
            User(1, "Saurabh Singh"),
            User(2, "Gaurav Singh"),
            User(3, "Ram Singh")
        )
    }
}