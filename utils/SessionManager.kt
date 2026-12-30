package com.example.lockin_safalta.utils

import android.content.Context
import com.example.lockin_safalta.view.AdminDashboardActivity
import com.example.lockin_safalta.view.MotivationAndFocusPage
import com.google.firebase.auth.FirebaseAuth

object SessionManager {

    private const val PREFS = "lockin_session"
    private const val KEY_ADMIN = "is_admin"


    private const val ADMIN_UID = "XhwpL6vutMS9FweJWeTV56lyCX2"

    private fun prefs(context: Context) =
        context.getSharedPreferences(
            PREFS,
            Context.MODE_PRIVATE
        )

    fun setAdminLoggedIn(context: Context, value: Boolean) {
        prefs(context).edit()
            .putBoolean(KEY_ADMIN, value)
            .apply()
    }

    fun isAdminLoggedIn(context: Context): Boolean {
        val currentUser = FirebaseAuth.getInstance().currentUser

        return currentUser != null &&
                currentUser.uid == ADMIN_UID &&
                prefs(context).getBoolean(KEY_ADMIN, false)
    }

    fun isUserLoggedIn(): Boolean {
        val currentUser = FirebaseAuth.getInstance().currentUser

        return currentUser != null &&
                currentUser.uid != ADMIN_UID
    }

    fun homeScreen(context: Context): Class<*>? {
        return when {
            isAdminLoggedIn(context) ->
                AdminDashboardActivity::class.java

            isUserLoggedIn() ->
                MotivationAndFocusPage::class.java

            else -> null
        }
    }

    fun logout(context: Context) {
        FirebaseAuth.getInstance().signOut()
        setAdminLoggedIn(context, false)
    }
}