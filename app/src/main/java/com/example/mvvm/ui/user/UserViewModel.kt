package com.example.mvvm.ui.user

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mvvm.model.User
import com.example.mvvm.repository.UserRepository

class UserViewModel : ViewModel() {
    private val userRepository = UserRepository()
    private val _users = MutableLiveData<List<User>>()

    val users : LiveData<List<User>>
        get() = _users

    fun loadUsers(){
        _users.value = userRepository.getUsers()
    }
}