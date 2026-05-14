package com.example.togalugombe.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Search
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

data class Character(
    val name: String,
    val image: Int
)

@Composable
fun GalleryScreen(
    navController: NavController
) {

    val characters = listOf(

        Character("Rama", R.drawable.rama),
        Character("Sita", R.drawable.sita),
        Character("Lakshmana", R.drawable.rama),
        Character("Hanuman", R.drawable.hanuman),
        Character("Ravana", R.drawable.ravana),
        Character("Sugriva", R.drawable.hanuman),
        Character("Vibheeshana", R.drawable.rama),
        Character("Jatayu", R.drawable.hanuman),
        Character("Mandodari", R.drawable.sita)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F3EA))
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = null,
                        modifier = Modifier.size(30.dp)
                    )
                }

                IconButton(
                    onClick = {

                        navController.navigate("scan")
                    }
                ) {

                    Card(
                        shape = RoundedCornerShape(10.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {

                        Text(
                            text = "📷",
                            fontSize = 22.sp,
                            modifier = Modifier.padding(6.dp)
                        )
                    }
                }
            }

            Text(
                text = "Puppet Gallery",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.width(20.dp))
        }

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Search characters...")
            },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = null
                )
            },
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            FilterButton("All", true)

            FilterButton("Heroes", false)

            FilterButton("Villains", false)

            FilterButton("Others", false)
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(characters) { character ->

                Card(
                    modifier = Modifier.clickable {

                        navController.navigate(
                            "detail/${character.name}"
                        )
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFFFFBF4)
                    )
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(10.dp)
                    ) {

                        Image(
                            painter = painterResource(id = character.image),
                            contentDescription = null,
                            modifier = Modifier
                                .size(90.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = character.name,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FilterButton(
    text: String,
    selected: Boolean
) {

    Button(
        onClick = { },
        colors = ButtonDefaults.buttonColors(
            containerColor =
                if (selected)
                    Color(0xFF4B1E00)
                else
                    Color.White
        ),
        shape = RoundedCornerShape(20.dp)
    ) {

        Text(
            text = text,
            color =
                if (selected)
                    Color.White
                else
                    Color.Black
        )
    }
}