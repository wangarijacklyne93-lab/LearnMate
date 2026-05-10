package com.learnmate.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Star
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import androidx.compose.ui.graphics.Brush
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LearnMateApp()
        }
    }
}

@Composable
fun LearnMateApp() {

    var selectedScreen by remember { mutableStateOf("home") }

    Column(modifier = Modifier.fillMaxSize()) {

        // SCREEN AREA
        Box(modifier = Modifier.weight(1f)) {

            when (selectedScreen) {

                "home" -> HomeScreen()

                "reminder" -> ReminderScreen()

                "progress" -> ProgressScreen()
            }
        }

        // CENTERED BUTTON BAR (CLEAN & PROFESSIONAL)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 300.dp, top = 100.dp ),
            horizontalArrangement = Arrangement.Center
        ) {

            Button(onClick = { selectedScreen = "home" }) {
                Text("Home")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(onClick = { selectedScreen = "reminder" }) {
                Text("Reminder")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(onClick = { selectedScreen = "progress" }) {
                Text("Progress")
            }
        }
    }
}

/* ---------------- HOME ---------------- */

@Composable
fun HomeScreen() {

    var topic by remember { mutableStateOf("") }
    val topics = remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF3EEFF),
                        Color(0xFFEDE7F6),
                        Color.White
                    )
                )
            )
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "LearnMate 📚",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6A4BBC)
        )

        Text(
            text = "Your Smart Study Partner 🎓",
            fontSize = 18.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(25.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                OutlinedTextField(
                    value = topic,
                    onValueChange = { topic = it },
                    label = { Text("Enter Topic") },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(15.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        if (topic.isNotEmpty()) {

                            topics.add(topic)

                            val database = FirebaseDatabase.getInstance()
                            val myRef = database.getReference("Topics")

                            myRef.push().setValue(topic)

                            topic = ""
                        }
                    },

                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF7E57C2)
                    ),
                    shape = RoundedCornerShape(50.dp)
                ) {

                    Text("+ Add Topic")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        topics.forEach {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                shape = RoundedCornerShape(20.dp)
            ) {

                Text(
                    text = it,
                    modifier = Modifier.padding(15.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "Daily Motivation 💜",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )


                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "\"Small progress each day adds up to big success.\"",
                    fontSize = 16.sp
                )
            }
        }
    }
}
/* ---------------- REMINDER ---------------- */

@Composable
fun ReminderScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF3EEFF),
                        Color(0xFFEDE7F6),
                        Color.White
                    )
                )
            )
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Study Reminder ⏰",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6A4BBC)
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(25.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(
                modifier = Modifier.padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Today's Reminder 💜",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "\"Study a little every day for better results.\"",
                    fontSize = 17.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}

/* ---------------- PROGRESS ---------------- */

@Composable
fun ProgressScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFF3EEFF),
                        Color(0xFFEDE7F6),
                        Color.White
                    )
                )
            )
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Your Progress 📊",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6A4BBC)
        )

        Spacer(modifier = Modifier.height(25.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(25.dp),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(
                modifier = Modifier.padding(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Learning Status 🚀",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "\"You are improving every single day!\"",
                    fontSize = 17.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}

