package dev.duekx.self_improvement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import dev.duekx.self_improvement.data.Task
import dev.duekx.self_improvement.data.User
import dev.duekx.self_improvement.ui.theme.SelfimprovementTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SelfImprovementApp()
        }
    }
}

@Composable
fun SelfImprovementApp() {
    val user = remember {
        User(
            id = "user1",
            username = "Alex",
            level = 7,
            xp = 450,
            completedTasks = listOf("task1", "task2")
        )
    }

    val tasks = remember {
        listOf(
            Task(
                id = "task1",
                title = "Morning Meditation",
                xpReward = 15,
                isCompleted = true,
            ),
            Task(
                id = "task2",
                title = "Read for 30 minutes",
                xpReward = 25,
                isCompleted = true,
            ),
            Task(
                id = "task3",
                title = "Workout",
                xpReward = 40,
                isCompleted = false,
            ),
            Task(
                id = "task4",
                title = "Practice Gratitude",
                xpReward = 10,
                isCompleted = false,
            )
        )
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Daily", "Weekly", "All")

    SelfimprovementTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            bottomBar = {
                BottomNavigationBar()
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(Color(0xFFF5F7FA))
            ) {
                // Header with user profile
                UserProfileHeader(user = user)

                // Tab bar
                TabRow(selectedTabIndex = selectedTab) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            text = { Text(title) }
                        )
                    }
                }

                TaskList(tasks = tasks)
            }
        }
    }
}
