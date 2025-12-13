package dev.duekx.self_improvement

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.duekx.self_improvement.data.Task

@Composable
fun TaskItem(task: Task) {
    Card(
        modifier = Modifier.Companion.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (task.isCompleted) Color(0xFFE8F5E9) else Color.Companion.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = { /* Handle task click */ }
    ) {
        Row(
            modifier = Modifier.Companion
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Companion.CenterVertically
        ) {
            // Checkbox
            IconButton(
                onClick = { /* Toggle completion */ },
                modifier = Modifier.Companion.size(32.dp)
            ) {
                Icon(
                    imageVector = if (task.isCompleted) Icons.Filled.CheckCircle else Icons.Default.Check,
                    contentDescription = "Complete task",
                    tint = if (task.isCompleted) Color(0xFF4CAF50) else Color.Companion.Gray,
                    modifier = Modifier.Companion.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.Companion.width(16.dp))

            // Task info
            Column(modifier = Modifier.Companion.weight(1f)) {
                Text(
                    text = task.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Companion.Medium,
                    color = if (task.isCompleted) Color.Companion.Gray else Color.Companion.Black
                )
            }

            // XP Reward
            Column(
                horizontalAlignment = Alignment.Companion.End
            ) {
                Text(
                    text = "+${task.xpReward} XP",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Companion.Bold,
                    color = Color(0xFFFFD700)
                )
            }
        }
    }
}