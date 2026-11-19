package com.example.module2

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.module2.ui.theme.Module2Theme

class Module3Task1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module2Theme {
                WaterTracker()
            }
        }
    }
}

data class Card(
    @DrawableRes val id: Int,
    val title: String,
    val description: String,
)

val cards = listOf(
    Card(id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Card(id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Card(id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
    Card(id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Card(id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Card(id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
    Card(id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Card(id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Card(id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
    Card(id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Card(id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Card(id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
)

@Composable
private fun ComposeCard(modifier: Modifier = Modifier, card: Card) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(5.dp)
            .background(
                shape = RoundedCornerShape(10),
                color = Color.LightGray
            ),
        content = {
            Image(
                modifier = Modifier
                    .weight(1.0f)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(10)
                    )
                    .clip(RoundedCornerShape(10)),
                painter = painterResource(card.id),
                contentDescription = card.description,
            )
            Column(modifier = Modifier
                .weight(1.0f)
                .padding(horizontal = 5.dp)
            ) {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    text = card.title
                )
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = card.description
                )
            }
        }
    )
}

@Composable
fun Task1() {
    Module2Theme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            content = { modifier ->
                LazyColumn(modifier = Modifier.padding(modifier)){
                    items(items = cards){
                        card -> ComposeCard(Modifier, card)
                    }
                }
            }
        )
    }
}

@Preview(
    name = "Task 1",
    showBackground = true,
    showSystemUi = true,
    device = "spec:parent=pixel_8,orientation=portrait"
)
@Composable
fun Task1Preview() {
    Module2Theme {
        Task1()
    }
}