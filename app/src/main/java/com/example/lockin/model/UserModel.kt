package com.example.lockin_apekshya.model

data class UserModel(
    val id: String = "",
    val email: String = "",
    val firstName: String = "",
    val lName: String = "",
    val role: String = "user",
    val blocked: Boolean = false
) {
    fun toMap(): Map<String, Any?> {
        return mapOf("firstName" to firstName, "lName" to lName, "blocked" to blocked)
    }
}
package com.example.lockin_safalta.model

data class UserModel(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "user"
)
