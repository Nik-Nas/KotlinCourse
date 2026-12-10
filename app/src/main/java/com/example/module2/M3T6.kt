package com.example.module2

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.example.module2.ui.theme.Module2Theme

class M3T6 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            Module2Theme {
                val windowSize = rememberWindowSizeClass()
                AdaptiveApp(windowSize.widthSizeClass)
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    @Composable
    fun rememberWindowSizeClass(): WindowSizeClass {
        val context = LocalContext.current
        val isPreview = LocalInspectionMode.current

        return if (isPreview) {
            val windowInfo = LocalWindowInfo.current
            val density = LocalDensity.current

            WindowSizeClass.calculateFromSize(
                DpSize(
                    width = with(density) { windowInfo.containerSize.width.toDp() },
                    height = with(density) { windowInfo.containerSize.height.toDp() }
                )
            )
        } else {
            calculateWindowSizeClass(activity = context as Activity)
        }
    }

    @Preview(
        showBackground = true, showSystemUi = true,
        device = "spec:width=673dp,height=841dp"
    )
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    @Composable
    fun AdaptiveAppPreview() {
        val windowSize = rememberWindowSizeClass()
        AdaptiveApp(windowSize.widthSizeClass)
    }
}


data class Tile(
    @DrawableRes val id: Int,
    val title: String,
    val description: String,
)

val tiles = listOf(
    Tile(
        id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Tile(
        id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Tile(
        id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
    Tile(
        id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Tile(
        id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Tile(
        id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
    Tile(
        id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Tile(
        id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Tile(
        id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    ),
    Tile(
        id = R.drawable.kotlin_logo,
        title = "Kotlin",
        description = "Kotlin programming language logo"
    ),
    Tile(
        id = R.drawable.homebrew_logo,
        title = "Homebrew",
        description = "Homebrew package manager logo"
    ),
    Tile(
        id = R.drawable.linux_logo,
        title = "Linux",
        description = "Linux operating system logo"
    )
)

@Composable
private fun ComposeTileImage(modifier: Modifier = Modifier, tile: Tile) {
    Image(
        modifier = modifier
            .background(
                color = Color.White,
                shape = RoundedCornerShape(10)
            )
            .clip(RoundedCornerShape(10)),
        painter = painterResource(tile.id),
        contentDescription = tile.description,
    )
}

@Composable
private fun ComposeTileDetails(modifier: Modifier = Modifier, tile: Tile) {
    Column(
        modifier = modifier
            .padding(horizontal = 5.dp)
    ) {
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = tile.title
        )
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = tile.description
        )
    }
}

@Composable
private fun ComposeTileVertical(modifier: Modifier = Modifier, tile: Tile) {
    Column(
        modifier = modifier
            .height(200.dp)
            .width(300.dp)
            .padding(5.dp)
            .background(
                shape = RoundedCornerShape(10),
                color = Color.LightGray
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.weight(5f),
            contentAlignment = Alignment.Center
        ) {
            ComposeTileImage(Modifier, tile)
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 5.dp),
            contentAlignment = Alignment.Center
        ) {
            ComposeTileDetails(Modifier, tile)
        }
    }
}

@Composable
private fun ComposeTileHorizontal(modifier: Modifier = Modifier, tile: Tile) {
    Row(
        modifier = modifier
            .height(200.dp)
            .width(500.dp)
            .padding(5.dp)
            .background(
                shape = RoundedCornerShape(10),
                color = Color.LightGray
            ),
    ) {
        Box(
            modifier = Modifier.weight(2f),
            contentAlignment = Alignment.Center
        ) {
            ComposeTileImage(Modifier, tile)
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 5.dp),
            contentAlignment = Alignment.Center
        ) {
            ComposeTileDetails(Modifier, tile)
        }
    }
}

@Composable
fun AdaptiveApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier) { innerPadding ->

        when (windowSize) {
            WindowWidthSizeClass.Compact -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                )
                {
                    LazyColumn(horizontalAlignment = Alignment.CenterHorizontally) {
                        items(items = tiles) { tile ->
                            ComposeTileVertical(Modifier, tile)
                        }
                    }
                }
            }

            WindowWidthSizeClass.Medium -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                )
                {
                    LazyColumn {
                        items(items = tiles) { card ->
                            ComposeTileHorizontal(Modifier, card)
                        }
                    }
                }
            }

            WindowWidthSizeClass.Expanded -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                )
                {
                    LazyColumn {
                        items(items = tiles) { card ->
                            ComposeTileHorizontal(Modifier, card)
                        }
                    }
                }
            }

            else -> {
                Text(
                    modifier = Modifier.fillMaxSize(),
                    text = "Unsupported screen type"
                )
            }
        }
    }
}