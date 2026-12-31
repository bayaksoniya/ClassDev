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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.c39b_soniya.R
import com.example.c39b_soniya.ui.theme.Black
import com.example.c39b_soniya.ui.theme.White

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
        MainBody()
        }
    }
}

@Composable
fun MainBody() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color= White)
    ) {
       Row(
           modifier = Modifier.fillMaxWidth()
//               .padding(start = 5.dp, end = 10.dp, top = 20.dp)
//               .padding(horizontal = 10.dp, vertical = 8.dp)
               .padding(all = 10.dp),
           horizontalArrangement = Arrangement.SpaceBetween
       ) {
           Icon(
               painterResource( id = R.drawable.baseline_arrow_back_ios_24),
               contentDescription = "back_arrow"
           )
           Text("sonia_bayak", style = TextStyle(fontWeight = FontWeight.W700,
               color = Black, fontStyle = FontStyle.Italic,
               textDecoration = TextDecoration.Underline, fontSize = 20.sp,
           ))
           Icon(
               painterResource( id = R.drawable.baseline_more_horiz_24),
               contentDescription = "more_vert"
           )

       }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painterResource(id = R.drawable.sonia),
                contentDescription = "null",
                modifier = Modifier.size(100.dp)
                .clip(shape = CircleShape),
                contentScale = ContentScale.Crop
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text("50")
                Text("Posts")
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text("100k")
                Text("Followers")
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text("1000")
                Text("Following")
            }
        }
        Column() {
            Text("Sonia_Bayak22")
            Text("This is my Instagram Account")
            Text("This is my description")
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Image(
                painterResource(id = R.drawable.sonia),
                contentDescription = "null",
                modifier = Modifier.size(50.dp)
                    .clip(shape = CircleShape),
                contentScale = ContentScale.Crop
            )
            Image(
                painterResource(id = R.drawable.sonia),
                contentDescription = "null",
                modifier = Modifier.size(50.dp)
                    .clip(shape = CircleShape),
                contentScale = ContentScale.Crop
            )
            Image(
                painterResource(id = R.drawable.sonia),
                contentDescription = "null",
                modifier = Modifier.size(50.dp)
                    .clip(shape = CircleShape),
                contentScale = ContentScale.Crop
            )
        }
    }

}
@Preview
@Composable
fun MainPreview(){
    MainBody()
}