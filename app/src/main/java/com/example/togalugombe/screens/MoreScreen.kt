package com.example.togalugombe.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Feedback
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun MoreScreen(
    navController: NavController
) {

    var darkTheme by remember {
        mutableStateOf(false)
    }

    val backgroundColor =
        if (darkTheme) Color(0xFF121212)
        else Color(0xFFF8F3EA)

    val cardColor =
        if (darkTheme) Color(0xFF1E1E1E)
        else Color.White

    val textColor =
        if (darkTheme) Color.White
        else Color.Black

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = null,
                tint = textColor,
                modifier = Modifier.size(34.dp)
            )

            Spacer(modifier = Modifier.width(20.dp))

            Text(
                text = "More",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = cardColor
            )
        ) {

            Column {

                MoreItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = null,
                            tint = textColor
                        )
                    },
                    title = "Language",
                    value = "Kannada",
                    textColor = textColor
                )

                Divider()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Outlined.DarkMode,
                        contentDescription = null,
                        tint = textColor
                    )

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "Dark Theme",
                        fontSize = 18.sp,
                        color = textColor,
                        modifier = Modifier.weight(1f)
                    )

                    Switch(
                        checked = darkTheme,
                        onCheckedChange = {
                            darkTheme = it
                        }
                    )
                }

                Divider()

                MoreItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.TextFields,
                            contentDescription = null,
                            tint = textColor
                        )
                    },
                    title = "Text Size",
                    value = "Medium",
                    textColor = textColor
                )

                Divider()

                MoreItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = textColor
                        )
                    },
                    title = "About Togalu-Gombe",
                    value = "",
                    textColor = textColor
                )

                Divider()

                MoreItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.HelpOutline,
                            contentDescription = null,
                            tint = textColor
                        )
                    },
                    title = "Help & Support",
                    value = "",
                    textColor = textColor
                )

                Divider()

                MoreItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.Feedback,
                            contentDescription = null,
                            tint = textColor
                        )
                    },
                    title = "Feedback",
                    value = "",
                    textColor = textColor
                )

                Divider()

                MoreItem(
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = textColor
                        )
                    },
                    title = "Credits",
                    value = "",
                    textColor = textColor
                )
            }
        }
    }
}

@Composable
fun MoreItem(
    icon: @Composable () -> Unit,
    title: String,
    value: String,
    textColor: Color
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        icon()

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = title,
            fontSize = 18.sp,
            color = textColor,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = value,
            fontSize = 16.sp,
            color = Color.Gray
        )
    }
}