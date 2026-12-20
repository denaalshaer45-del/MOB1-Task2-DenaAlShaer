package com.example.daydream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.daydream.ui.theme.DaydreamTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DaydreamTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DaydreamApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Topic(val name: String, val courses: Int, val imageResource: Int)

@Composable
fun DaydreamApp(modifier: Modifier = Modifier) {
    val topics = listOf(
        Topic("Architecture", 58, R.drawable.architecture),
        Topic("Automotive", 30, R.drawable.automotive),
        Topic("Biology", 90, R.drawable.biology),
        Topic("Business", 78, R.drawable.business),
        Topic("Crafts", 121, R.drawable.crafts),
        Topic("Culinary", 118, R.drawable.culinary),
        Topic("Design", 423, R.drawable.design),
        Topic("Drawing", 326, R.drawable.drawing),
        Topic("Ecology", 58, R.drawable.ecology),
        Topic("Engineering", 71, R.drawable.engineering),
        Topic("Fashion", 92, R.drawable.fashion),
        Topic("Film", 165, R.drawable.film),
        Topic("Finance", 78, R.drawable.finance),
        Topic("Gaming", 164, R.drawable.gaming),
        Topic("Geology", 54, R.drawable.geology),
        Topic("History", 55, R.drawable.history),
        Topic("Journalism", 23, R.drawable.journalism),
        Topic("Law", 67, R.drawable.law),
        Topic("Lifestyle", 82, R.drawable.lifestyle),
        Topic("Music", 66, R.drawable.music),
        Topic("Painting", 64, R.drawable.painting),
        Topic("Photography", 321, R.drawable.photography),
        Topic("Physics", 34, R.drawable.physics),
        Topic("Tech", 118, R.drawable.tech)
    )

    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = "Daydream",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(topics) { topic ->
                TopicCard(topic = topic)
            }
        }
    }
}

@Composable
fun TopicCard(topic: Topic, modifier: Modifier = Modifier) {
    Card(modifier = modifier.height(68.dp)) {
        Row {
            Image(
                painter = painterResource(topic.imageResource),
                contentDescription = null,
                modifier = Modifier.size(68.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(8.dp)) {
                Text(
                    text = topic.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = "⠿ ${topic.courses}",
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DaydreamPreview() {
    DaydreamTheme {
        DaydreamApp()
    }
}