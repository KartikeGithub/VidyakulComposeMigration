package com.vijayi.vidyakulxml.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.vijayi.vidyakulxml.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommonTopBar(onBackClick: () -> Unit, title: String) {
    TopAppBar(
        title = {
            Text(
                text = "Users",
                color = Color.Black
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = title,
                    tint = Color.Black
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = colorResource(id = R.color.bar_color),
            titleContentColor = Color.Black,
            navigationIconContentColor = Color.Black
        ),
        //windowInsets = WindowInsets.statusBars,
        windowInsets = WindowInsets(0.dp),
        modifier = Modifier.shadow(4.dp) //it will give us manual elevation
    )
}