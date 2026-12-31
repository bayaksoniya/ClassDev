package com.example.c39b_soniya.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.c39b_soniya.R
import com.example.c39b_soniya.ui.theme.PurpleGrey40


class SpotifyActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpotifyBody()
        }
    }
}

@Composable
fun SpotifyBody() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = PurpleGrey40)
            .padding(start = 10.dp, end = 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 50.dp, bottom = 25.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recently Played",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    color = Color.Black
                ),
                modifier = Modifier.weight(1f)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.settings),
                    contentDescription = "Settings",
                    modifier = Modifier.size(30.dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.iconsnotification),
                    contentDescription = "Notifications",
                    modifier = Modifier.size(30.dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.iconshistory),
                    contentDescription = "History",
                    modifier = Modifier.size(30.dp)
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.lanadel),
                    contentDescription = null,
                    modifier = Modifier
                        .size(95.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Lana Del Rey",
                    style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.yabesh),
                    contentDescription = null,
                    modifier = Modifier
                        .size(95.dp)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Yabesh Thapa",
                    style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 15.sp,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth().padding(top = 40.dp, bottom = 40.dp, start = 5.dp))
        {
            Image(
                painter = painterResource(id = R.drawable.haha),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp), contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(start = 12.dp, top = 15.dp)) {
                Text(
                    text = "#SPOTIFYWRAPPED",
                    style = TextStyle(
                        fontWeight = FontWeight.Normal,
                        fontSize = 15.sp,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(top = 10.dp, start = 10.dp)
                )
                Text(
                    text = "Your 2025 in review",
                    style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 25.sp,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(top = 5.dp, start = 10.dp)
                )
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            Column(horizontalAlignment = Alignment.Start) {
                Image(
                    painter = painterResource(id = R.drawable.lanadel),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Your top songs 2025",
                    style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Image(
                    painter = painterResource(id = R.drawable.lanadel),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Your artists revealed",
                    style = TextStyle(
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp,
                        color = Color.Black
                    ),
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
        }
        Text(
            text = "Editor's picks",
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                color = Color.Black
            ),
            modifier = Modifier.padding(top = 15.dp, bottom = 15.dp)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(15.dp)) {
            Column(horizontalAlignment = Alignment.Start) {
                Image(
                    painter = painterResource(id = R.drawable.yabesh),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Enhypen, illit, Serrafim",
                    style = TextStyle(
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    ),
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            Column(horizontalAlignment = Alignment.Start) {
                Image(
                    painter = painterResource(id = R.drawable.haha),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Post Malone, Justin Bieber, SZA",
                    style = TextStyle(
                        fontWeight = FontWeight.Normal,
                        fontSize = 13.sp,
                        color = Color.DarkGray
                    ),
                    textAlign = TextAlign.Start,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}
@Preview
@Composable
fun SpotifyPreview() {
    SpotifyBody()
}