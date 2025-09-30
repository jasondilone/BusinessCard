package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Card()
            }
        }
    }
}

@Composable
fun BusinessApp(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.businesscard_bg),
            contentDescription = "Background",
            modifier = modifier
                .border(5.dp, Color.LightGray)
        )
    }
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Image(
            painter = painterResource(R.drawable.business_card_portrait),
            contentDescription = "Portrait",
            modifier
                .padding(horizontal = 150.dp)
                .offset(110.dp, 100.dp)
        )
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 290.dp)
            .padding(horizontal = 40.dp)
    ) {
        Text(
            text = "Jason Dilone",
            color = Color.White,
            fontSize = 30.sp
        )
        Text(
            text = "Software Developer",
            color = Color.White,
            fontSize = 15.sp
        )
        Text(
            text = "Jasond@gmail.com",
            color = Color.LightGray
        )
        Text(
            text = "123-456-7890",
            color = Color.LightGray
        )
    }
}

@Preview
@Composable
fun Card() {
    BusinessApp(modifier = Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
}
