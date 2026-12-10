package com.example.module2.ui.navigation

import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module2.ui.screen.DetailsScreen
import com.example.module2.ui.screen.HomeScreen
import com.example.module2.ui.theme.Module2Theme


class MainApp : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Module2Theme {
                MainAppScreen()
            }
        }
    }
}

@Composable
fun MainAppScreen(){
    val navController = rememberNavController()
    Scaffold{ innerPadding ->
        NavHost(
            modifier = Modifier.padding(innerPadding),
            navController = navController,
            startDestination = Home
        ) {
            composable<Home> {
                HomeScreen(
                    onDetailsClick = {
                        navController.navigate(Details)
                    })
            }
            composable<Details> {
                DetailsScreen(
                    onBackClick = {
                        navController.popBackStack()
                    })
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainAppScreenPreview(){
    Module2Theme {
        MainAppScreen()
    }
}