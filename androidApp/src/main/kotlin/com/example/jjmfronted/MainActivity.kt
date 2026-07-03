package com.example.jjmfronted

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.jjmfronted.models.User
import com.example.jjmfronted.worker.WorkScheduler

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        WorkScheduler.schedule(applicationContext)

        setContent {
            App(
                onUserChanged = { user ->
                    saveUserId(applicationContext, user)
                }
            )
        }
    }
}

private fun saveUserId(context: Context, user: User) {
    context.getSharedPreferences("session", Context.MODE_PRIVATE)
        .edit()
        .putInt("user_id", user.id)
        .apply()
}

fun getUserId(context: Context): Int {
    return context.getSharedPreferences("session", Context.MODE_PRIVATE)
        .getInt("user_id", -1)
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}