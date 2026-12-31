package com.example.c39b_soniya.repo

import com.example.c39b_soniya.model.UserModel

interface UserRepo {

    fun login(email: String, password: String,callback: (Boolean, String) -> Unit)
    fun register( email: String, password: String, callback: (Boolean, String, String) -> Unit)
    fun addUserToDatabase( id: String, model: UserModel, callback: (Boolean, String) -> Unit)
    fun editProfile(userId: String,model: UserModel,callback: (Boolean, String) -> Unit)
    fun deleteUser(userId: String,callback: (Boolean, String) -> Unit)
    fun getUserById(id: String, callback: (Boolean, String, UserModel?) -> Unit)
    fun getAllUsers(callback: (Boolean, String,List<UserModel>?) -> Unit)
    fun logOut(callback: (Boolean, String) -> Unit)

    fun forgetPassword(email: String, callback: (Boolean, String) -> Unit)
}
