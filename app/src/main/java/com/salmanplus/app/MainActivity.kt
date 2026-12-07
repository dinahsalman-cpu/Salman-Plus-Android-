
package com.salmanplus.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SalmanPlusApp()
        }
    }
}

@Composable
fun SalmanPlusApp() {
    val navy = Color(0xFF101B35)
    val gold = Color(0xFFFFC857)

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(navy)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SALMAN PLUS",
                color = gold,
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Learn. Grow. Succeed.",
                color = Color.White,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(36.dp))

            DashboardCard("Study Materials")
            DashboardCard("Practice Tests")
            DashboardCard("My Performance")
            DashboardCard("My Profile")
        }
    }
}

@Composable
fun DashboardCard(title: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 7.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(20.dp),
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF101B35)
        )
    }
}
