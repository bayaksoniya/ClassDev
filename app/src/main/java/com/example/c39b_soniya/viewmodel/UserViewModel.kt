package com.example.c39b_soniya.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.c39b_soniya.model.UserModel
import com.example.c39b_soniya.repo.UserRepo

class UserViewModel(val userRepo: UserRepo) : ViewModel() {
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    private val _users = MutableLiveData<UserModel?>()
    val users: MutableLiveData<UserModel?> get() = _users

    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUsers: MutableLiveData<List<UserModel>?> get() = _allUsers

    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        userRepo.login(email, password) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun register(
        email: String, password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        _loading.postValue(true)
        userRepo.register(email, password) { success, msg, userID ->
            _loading.postValue(false)
            callback(success, msg, userID)
        }
    }

    fun addUserToDatabase(
        id: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        userRepo.addUserToDatabase(id, model) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun editProfile(
        userId: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.postValue(true)
        userRepo.editProfile(userId, model) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun deleteUser(userId: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.deleteUser(userId) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun getUserById(
        id: String,
        callback: (Boolean, String, UserModel?) -> Unit
    ) {
        _loading.postValue(true)
        try {
            userRepo.getUserById(id) { success, msg, user ->

                _users.postValue(user)

            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun getAllUser(
        callback: (
            Boolean,
            String, List<UserModel>?
        ) -> Unit
    ) {
        _loading.postValue(true)
        try {
            userRepo.getAllUsers() { success, msg, user ->
                _allUsers.postValue(user)
            }
        } finally {
            _loading.postValue(false)
        }
    }

    fun logout(callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.logOut { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit) {
        _loading.postValue(true)
        userRepo.forgetPassword(email) { success, msg ->
            _loading.postValue(false)
            callback(success, msg)
        }
    }
}