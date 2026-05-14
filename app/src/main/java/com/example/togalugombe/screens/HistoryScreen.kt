package com.example.togalugombe.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PlayArrow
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

data class HistoryVideo(
    val title: String,
    val time: String,
    val description: String,
    val image: Int
)

@Composable
fun HistoryScreen(
    navController: NavController
) {

    val videos = listOf(

        HistoryVideo(
            "The Art of Leather Puppetry",
            "04:32",
            "How raw leather is cured, carved and crafted into beautiful puppets.",
            R.drawable.rama
        ),

        HistoryVideo(
            "Behind the Shadows",
            "03:16",
            "A look into the traditional Togalu-Gombe backstage performance.",
            R.drawable.hanuman
        ),

        HistoryVideo(
            "Stories That Live On",
            "05:09",
            "Why these ancient stories continue to inspire generations.",
            R.drawable.sita
        ),

        HistoryVideo(
            "Colours from Nature",
            "02:41",
            "How natural dyes bring life and colour to the puppets.",
            R.drawable.rama
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F3EA))
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = null,
                modifier = Modifier.size(34.dp),
                tint = Color.Black
            )

            Spacer(modifier = Modifier.width(20.dp))

            Text(
                text = "History Feed",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                bottom = 100.dp
            )
        ) {

            items(videos) { video ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(30.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {

                    Row(
                        modifier = Modifier.padding(18.dp)
                    ) {

                        Box {

                            Image(
                                painter = painterResource(id = video.image),
                                contentDescription = null,
                                modifier = Modifier
                                    .size(width = 140.dp, height = 180.dp)
                                    .clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .align(Alignment.Center)
                                    .clip(CircleShape)
                                    .background(Color.White),
                                contentAlignment = Alignment.Center
                            ) {

                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = Color.Black,
                                    modifier = Modifier.size(42.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(20.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = video.title,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 30.sp,
                                color = Color.Black
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = video.time,
                                fontSize = 18.sp,
                                color = Color.DarkGray
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = video.description,
                                fontSize = 18.sp,
                                lineHeight = 26.sp,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}