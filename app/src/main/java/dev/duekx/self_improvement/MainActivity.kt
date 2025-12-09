package dev.duekx.self_improvement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.duekx.self_improvement.data.Task
import dev.duekx.self_improvement.ui.theme.SelfimprovementTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SelfimprovementTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 15.dp, vertical = 30.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Tasks(
                            tasks = listOf(Task("", "Task 1", 1), Task("", "Task jfhdusdjghjsdgbhjsdghsjikgfjh", 1)),
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun Tasks(tasks: List<Task>) {
    Text(text = "Tasks", fontSize = 20.sp)
    Row(
        horizontalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            tasks.forEach { Text(it.title) }
        }
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            tasks.forEach { Text("${it.xpReward} XP") }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SelfimprovementTheme {
        Greeting("Android")
    }
}