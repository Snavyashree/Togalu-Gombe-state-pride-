package com.example.togalugombe.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun BottomBar(
    selected: Int,
    onSelectedChange: (Int) -> Unit
) {

    NavigationBar {

        NavigationBarItem(
            selected = selected == 0,
            onClick = { onSelectedChange(0) },
            icon = {
                Icon(Icons.Default.Home, contentDescription = null)
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = selected == 1,
            onClick = { onSelectedChange(1) },
            icon = {
                Icon(Icons.Default.Menu, contentDescription = null)
            },
            label = {
                Text("Gallery")
            }
        )

        NavigationBarItem(
            selected = selected == 2,
            onClick = { onSelectedChange(2) },
            icon = {
                Icon(Icons.Default.Search, contentDescription = null)
            },
            label = {
                Text("Scan")
            }
        )

        NavigationBarItem(
            selected = selected == 3,
            onClick = { onSelectedChange(3) },
            icon = {
                Icon(Icons.Default.Info, contentDescription = null)
            },
            label = {
                Text("History")
            }
        )

        NavigationBarItem(
            selected = selected == 4,
            onClick = { onSelectedChange(4) },
            icon = {
                Icon(Icons.Default.MoreVert, contentDescription = null)
            },
            label = {
                Text("More")
            }
        )
    }
}