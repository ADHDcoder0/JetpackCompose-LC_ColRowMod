package com.example.lccolumnrowmodifier


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lccolumnrowmodifier.ui.theme.LcColumnRowModifierTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
              Row(
                modifier = Modifier
                    .fillMaxSize(0.99f)
                  .width(1920.dp)
                  .height(3600.dp)
                .fillMaxHeight(0.7f)
                .fillMaxWidth(0.6f)
                    .background(Color.Red)
                    .requiredWidth(300.dp)
                    .padding(21.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text("Hello", modifier = Modifier.offset(50.dp, 20.dp)
                    .background(Color.Blue))
                Text("world")
                Text("Why")
            }
            Column(
                modifier= Modifier
                    .fillMaxSize()
                    .background(Color.Blue)
                    .padding(20.dp)
                    .border(10.dp,Color.Yellow),

                    verticalArrangement = Arrangement.SpaceEvenly ,
            ){
                Text(Name())
            }
        }
    }}
@Composable
fun Name ( ):String{
    return "My name is Kushagra"
}