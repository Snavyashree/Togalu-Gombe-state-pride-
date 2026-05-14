package com.example.togalugombe.navigation

sealed class BottomNav(val route: String) {

    object Home : BottomNav("home")
    object Gallery : BottomNav("gallery")
}

