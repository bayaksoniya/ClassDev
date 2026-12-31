package com.example.c39b_soniya.model

data class UserModel(
    val id: String= "",
    val email: String= "",
    val password: String= "",
    val fName: String= "",
    val lName: String= ""
){
fun toMap(): Map<String, Any> {
    return mapOf(
        "fName" to fName,
        "lName" to lName
    )
}
}