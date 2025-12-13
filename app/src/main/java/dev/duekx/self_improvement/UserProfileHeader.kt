package dev.duekx.self_improvement

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.duekx.self_improvement.data.User

@Composable
fun UserProfileHeader(user: User) {
    Card(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Companion.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.Companion.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.Companion.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Companion.CenterVertically
            ) {
                // User info
                Row(verticalAlignment = Alignment.Companion.CenterVertically) {
                    Box(
                        modifier = Modifier.Companion
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF6C63FF)),
                        contentAlignment = Alignment.Companion.Center
                    ) {
                        Text(
                            text = user.username.first().toString(),
                            color = Color.Companion.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Companion.Bold
                        )
                    }

                    Spacer(modifier = Modifier.Companion.width(16.dp))

                    Column {
                        Text(
                            text = user.username,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Companion.Bold
                        )
                        Text(
                            text = "Level ${user.level}",
                            fontSize = 16.sp,
                            color = Color.Companion.Gray
                        )
                    }
                }

                // XP Badge
                Box(
                    modifier = Modifier.Companion
                        .clip(androidx.compose.foundation.shape.RoundedCornerShape(16.dp))
                        .background(Color(0xFFFFD700))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "${user.xp} XP",
                        color = Color.Companion.Black,
                        fontWeight = FontWeight.Companion.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.Companion.height(16.dp))

            // XP Progress Bar
            Column {
                Row(
                    modifier = Modifier.Companion.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "XP Progress",
                        fontSize = 14.sp,
                        color = Color.Companion.Gray
                    )
                    Text(
                        text = "${user.xp}",
                        fontSize = 14.sp,
                        color = Color.Companion.Gray
                    )
                }

                Spacer(modifier = Modifier.Companion.height(8.dp))

                XPProgressBar(
                    progress = user.xp.toFloat(),
                    modifier = Modifier.Companion
                        .fillMaxWidth()
                        .height(10.dp)
                )
            }
        }
    }
}