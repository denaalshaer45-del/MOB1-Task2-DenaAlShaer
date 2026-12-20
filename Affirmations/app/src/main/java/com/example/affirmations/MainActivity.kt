package com.example.affirmations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.affirmations.ui.theme.AffirmationsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AffirmationsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AffirmationList(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Affirmation(val text: String, val imageResource: Int)

@Composable
fun AffirmationList(modifier: Modifier = Modifier) {
    val affirmations = listOf(
        Affirmation("I am strong.", R.drawable.image1),
        Affirmation("I believe in myself.", R.drawable.image2),
        Affirmation("Each day is a new opportunity to grow and be a better version of myself.", R.drawable.image3),
        Affirmation("Every challenge in my life is an opportunity to learn from.", R.drawable.image4),
        Affirmation("I have so much to be grateful for.", R.drawable.image5),
        Affirmation("Good things are always coming into my life.", R.drawable.image6),
        Affirmation("New opportunities await me at every turn.", R.drawable.image7),
        Affirmation("I have the courage to follow my heart.", R.drawable.image8),
        Affirmation("Things will unfold at precisely the right time.", R.drawable.image9),
        Affirmation("I will be present in all the moments that this day brings.", R.drawable.image10)
    )

    LazyColumn(modifier = modifier) {
        items(affirmations) { affirmation ->
            AffirmationCard(affirmation = affirmation)
        }
    }
}

@Composable
fun AffirmationCard(affirmation: Affirmation, modifier: Modifier = Modifier) {
    Card(modifier = modifier.padding(8.dp)) {
        Column {
            Image(
                painter = painterResource(affirmation.imageResource),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = affirmation.text,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AffirmationPreview() {
    AffirmationsTheme {
        AffirmationList()
    }
}