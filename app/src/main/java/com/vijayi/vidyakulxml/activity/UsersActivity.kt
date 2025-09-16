package com.vijayi.vidyakulxml.activity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.vijayi.vidyakulxml.R
import com.vijayi.vidyakulxml.ui.UsersScreen
import com.vijayi.vidyakulxml.viewmodels.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UsersActivity : ComponentActivity() {

    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()

        setContent {
            MaterialTheme {


                val recentUsers by viewModel.usersResult.observeAsState()

                LaunchedEffect(Unit) {
                    viewModel.getUsers()
                }

                UsersScreen(
                    usersResult = recentUsers
                )
            }
        }

    }
}