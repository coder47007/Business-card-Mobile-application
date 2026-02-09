package com.example.assignment1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// This import must match your project structure.
// If "Assignment1Theme" turns red, check your ui/theme/Theme.kt file to see the exact name.
import com.example.assignment1.ui.theme.Assignment1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Assignment1Theme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFFD2E8D4) // The light green background color
                ) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    // We use a Column to stack the Main Info (Top) and Contact Info (Bottom)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        // --- TOP SECTION (Logo, Name, Title) ---
        // We use a Column here to center these 3 items together
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.weight(1f) // Takes up most of the screen space
        ) {
            // The Android Logo
            // Ensure you have an image named "android_logo" in res/drawable
            val image = painterResource(R.drawable.android_logo)

            Box(
                modifier = Modifier
                    .size(120.dp)
                    .background(Color(0xFF073042)) // Dark blue square background behind logo
            ) {
                Image(
                    painter = image,
                    contentDescription = "Android Logo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Name
            Text(
                text = "Jennifer Doe",
                fontSize = 40.sp,
                fontWeight = FontWeight.Light,
                color = Color.Black
            )

            // Title
            Text(
                text = "Android Developer Extraordinaire",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF006D3B) // Dark Green text
            )
        }

        // --- BOTTOM SECTION (Contact Details) ---
        Column(
            modifier = Modifier
                .padding(bottom = 50.dp) // Space from bottom of screen
        ) {
            ContactRow(
                text = "+11 (123) 444 555 666",
                icon = Icons.Rounded.Phone
            )
            ContactRow(
                text = "@AndroidDev",
                icon = Icons.Rounded.Share
            )
            ContactRow(
                text = "jen.doe@android.com",
                icon = Icons.Rounded.Email
            )
        }
    }
}

// A reusable "Helper" Composable for the contact rows
@Composable
fun ContactRow(text: String, icon: ImageVector) {
    Row(
        modifier = Modifier.padding(bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFF006D3B), // Dark Green Icon
            modifier = Modifier.padding(end = 20.dp)
        )
        Text(
            text = text,
            color = Color.Black,
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    Assignment1Theme {
        Surface(color = Color(0xFFD2E8D4)) {
            BusinessCard()
        }
    }
}