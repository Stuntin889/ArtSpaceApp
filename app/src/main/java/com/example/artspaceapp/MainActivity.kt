package com.example.artspaceapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ArtSpaceApp()
            }
        }
    }
}

data class Artwork(
    val imageRes: Int,
    val title: String,
    val artist: String
)

@Composable
fun ArtSpaceApp() {

    val artworks = listOf(
        Artwork(R.drawable.art_1, "Abstract Art", "Unknown Artist (2023)"),
        Artwork(R.drawable.art_2, "Mountain Landscape", "Nature Photo (2022)"),
        Artwork(R.drawable.art_3, "Starry Night", "Vincent van Gogh (1889)")
    )

    var index by remember { mutableStateOf(0) }
    val current = artworks[index]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Image(
            painter = painterResource(id = current.imageRes),
            contentDescription = current.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = current.title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = current.artist,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(
                onClick = {
                    index = if (index == 0) artworks.lastIndex else index - 1
                }
            ) {
                Text("Previous")
            }

            Button(
                onClick = {
                    index = if (index == artworks.lastIndex) 0 else index + 1
                }
            ) {
                Text("Next")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    MaterialTheme {
        ArtSpaceApp()
    }
}