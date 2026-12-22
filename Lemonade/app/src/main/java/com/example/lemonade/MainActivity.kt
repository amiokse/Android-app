package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SqueezeLemon()
        }
    }
}

@Composable
fun SqueezeLemon(modifier: Modifier = Modifier) {
    var currentStep by remember { mutableIntStateOf(1) }

    var squeezeCount by remember { mutableIntStateOf(0) }
    var requiredSqueezes by remember { mutableIntStateOf(Random.nextInt(2, 8)) }

    val imageResource = when (currentStep) {
        1 -> R.drawable.lemon_tree
        2 -> R.drawable.lemon_squeeze
        3 -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }
    val textResource = when (currentStep) {
        1 -> R.string.Lemontree
        2 -> R.string.Lemon
        3 -> R.string.Glassoflemonade
        else -> R.string.Emptyglass
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Yellow)
                .padding(top = 40.dp, bottom = 10.dp),
            contentAlignment = Alignment.Center
        ){
            Text(
                text = stringResource(R.string.app_name),
                fontSize = 20.sp
            )
        }
    }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(imageResource),
            contentDescription = null,
            modifier = Modifier.clickable {
                when (currentStep) {
                    1 -> {
                        currentStep = 2
                        requiredSqueezes = Random.nextInt(2, 8)
                        squeezeCount = 0
                    }
                    2 -> {
                        squeezeCount++
                        if (squeezeCount >= requiredSqueezes) {
                            currentStep = 3
                        }
                    }
                    3 -> {
                        currentStep = 4
                    }
                    4 -> {
                        currentStep = 1
                    }
                }
            }
        )
        Text(
            text = stringResource(textResource),
            fontSize = 17.sp,
        )
    }
}
