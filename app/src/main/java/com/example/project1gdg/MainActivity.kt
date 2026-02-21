package com.example.project1gdg

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    AryaProfileCard()
                }
            }
        }
    }
}

@Composable
fun AryaProfileCard() {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val rotation = remember { Animatable(0f) }

    fun openLink(url: String) {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    val backgroundGradient = Brush.verticalGradient(
        listOf(Color(0xFFEDE7F6), Color(0xFFD1C4E9))
    )

    Box(
        modifier = Modifier
            .size(320.dp, 470.dp)
            .graphicsLayer {
                rotationY = rotation.value
                cameraDistance = 12 * density
                shape = RoundedCornerShape(30.dp)
                clip = true
            }
            .background(backgroundGradient)
            .clickable {
                scope.launch {
                    val target = if (rotation.value % 360 < 180) 180f else 360f
                    rotation.animateTo(
                        target,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessLow
                        )
                    )
                }
            }
            .clip(RoundedCornerShape(30.dp)),
        contentAlignment = Alignment.Center
    ) {

        val showFront =
            rotation.value % 360 <= 90f || rotation.value % 360 >= 270f

        if (showFront) {

            // ================= FRONT SIDE =================
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {

                Image(
                    painter = painterResource(R.drawable.profil1),
                    contentDescription = "Profile Photo",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(24.dp))
                )

                Spacer(Modifier.height(18.dp))

                Text(
                    "Muhammad Arya",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Developer • Network Enthusiast",
                    color = Color(0xFF6A5AE0)
                )

                Spacer(Modifier.height(14.dp))

                Text(
                    "Building apps, networks, and dreams into reality.",
                    fontSize = 13.sp,
                    color = Color.DarkGray
                )

                Spacer(Modifier.height(24.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                    IconButton(onClick = { openLink("https://linkedin.com/") }) {
                        Icon(Icons.Default.Work, contentDescription = "LinkedIn")
                    }

                    IconButton(onClick = { openLink("https://github.com/AryaPradja") }) {
                        Icon(Icons.Default.Code, contentDescription = "GitHub")
                    }

                    IconButton(onClick = {
                        openLink("mailto:radhitya170306m@gmail.com")
                    }) {
                        Icon(Icons.Default.Email, contentDescription = "Email")
                    }
                }

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {
                        openLink("https://www.instagram.com/ra.pradja/")
                    },
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color(0xFF7F00FF), Color(0xFFE100FF))
                            ),
                            RoundedCornerShape(50)
                        )
                ) {
                    Text("Contact Me", color = Color.White)
                }
            }

        } else {


            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE53888))
                    .padding(24.dp)
                    .graphicsLayer { rotationY = 180f }
            ) {

                Image(
                    painter = painterResource(R.drawable.octasushi),
                    contentDescription = "Octavia Photo",
                    modifier = Modifier
                        .size(150.dp)
                        .clip(RoundedCornerShape(48.dp))
                )

                Spacer(Modifier.height(18.dp))

                Text(
                    "Octavia Rahmadhani",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.White
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "Not just my today,\n" +
                            "not just my tomorrow,\n" +
                            "but my forever.\n\n" +
                            "— Arya",
                    lineHeight = 22.sp,
                    fontSize = 14.sp,
                    color = Color.White,
                )

                Spacer(Modifier.height(16.dp))

                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Love Icon",
                    tint = Color(0xFFE91E63),
                    modifier = Modifier.size(36.dp)
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    "My Bini",
                    fontSize = 11.sp,
                    color = Color.White
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewAryaProfileCard() {
    MaterialTheme {
        AryaProfileCard()
    }
}