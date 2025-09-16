package com.vijayi.vidyakulxml.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.vijayi.vidyakulxml.models.Users

@Composable
fun UsersScreen(
    usersResult: Result<List<Users>>?
){

    Scaffold(
        topBar = {
            //CommonTopBar(onBackClick = {  }, "Users list")
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            when {
                usersResult == null -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                usersResult.isFailure -> {
                    Text(
                        text = "Error loading users",
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                else -> {
                    val users = usersResult.getOrNull().orEmpty()

                    Column {
                        if (users.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth()
                            ) {
                                Text(
                                    text = "No users found",
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            }
                        } else {
                            LazyColumn(modifier = Modifier.fillMaxWidth(),
                                userScrollEnabled = false) {
                                items(users) { user ->
                                    UserItem(user = user)
                                }
                            }

//                            Column {
//                                users.forEach { user ->
//                                    UserItem(user = user)
//                                }
//                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        }

    }
}

@Composable
fun UserItem(
    user: Users,
) {
    Spacer(modifier = Modifier.height(10.dp))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /*handle click*/ },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp) // space between text items
        ) {
            Text(
                text = user.name ?: "Unknown name",
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = user.username ?: "Unknown username",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = user.email ?: "Unknown email",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = user.phone ?: "Unknown phone",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }

    Spacer(modifier = Modifier.height(10.dp))
}
