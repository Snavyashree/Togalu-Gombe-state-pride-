package com.example.togalugombe.screens

import android.R.attr.name
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.togalugombe.R

@Composable
fun DetailScreen(
    navController: NavController,
    name: String
) {
    val image =
        when(name) {

            "Hanuman" -> R.drawable.hanuman
            "Rama" -> R.drawable.rama
            "Sita" -> R.drawable.sita
            else -> R.drawable.ravana
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F3EA))
            .verticalScroll(rememberScrollState())
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {

                Icon(
                    imageVector = Icons.Outlined.ArrowBack,
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
            }

            Text(
                text = name,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Icon(
                imageVector = Icons.Outlined.FavoriteBorder,
                contentDescription = null,
                modifier = Modifier.size(30.dp)
            )
        }

        Image(
            painter = painterResource(id = image),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp),
            contentScale = ContentScale.Crop
        )

        Card(
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(
                topStart = 30.dp,
                topEnd = 30.dp
            ),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = name,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "The Mighty Devotee",
                    fontSize = 22.sp,
                    color = Color.DarkGray
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row {

                    Tag("Hero")

                    Spacer(modifier = Modifier.width(10.dp))

                    Tag("Vanara")
                }

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text =
                        "$name is one of the famous characters in Togalu Gombe stories. The character is known for wisdom, strength, courage and devotion.",
                    fontSize = 18.sp,
                    lineHeight = 28.sp
                )

                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = "Powers",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                PowerItem("Super Strength")

                PowerItem("Flight")

                PowerItem("Shape Shifting")

                PowerItem("Devotion")

                PowerItem("Wisdom")

                PowerItem("Leadership")

                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }
}

@Composable
fun Tag(
    text: String
) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF4E5)
        )
    ) {

        Text(
            text = text,
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
        )
    }
}

@Composable
fun PowerItem(
    text: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Text(
            text = text,
            modifier = Modifier.padding(20.dp),
            fontSize = 18.sp
        )
    }
}