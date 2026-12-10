package com.example.module2.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.module2.ui.theme.Module2Theme
import com.example.module2.ui.viewmodel.CounterViewModel

class Module3Task4 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Module2Theme {
                CounterScreen()
            }
        }
    }
}

@Composable
fun CounterScreen(
    modifier: Modifier = Modifier,
    counterViewModel: CounterViewModel = viewModel()
) {
    CounterScreenUI(
        counter = counterViewModel.counter,
        onIncreaseClick = { counterViewModel.onCounterIncrease() },
        modifier = modifier
    )
}

@Composable
fun CounterScreenUI(
    counter: Int,
    onIncreaseClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier.width(IntrinsicSize.Max)
            ) {
                Text(text = "Counter: $counter")

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(5.dp),
                    onClick = { onIncreaseClick() }
                ) {
                    Text(
                        textAlign = TextAlign.Center,
                        text = "+1"
                    )
                }
            }
        }
    }
}


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun CounterScreenInteractivePreview() {
    var counter by remember{ mutableIntStateOf(0) }
    Module2Theme {
        CounterScreenUI(
            counter = counter,
            onIncreaseClick = {counter++}
        )
    }
}