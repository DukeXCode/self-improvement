package dev.duekx.self_improvement

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigationBar() {
    NavigationBar {
        NavigationBarItem(
            icon = { /* Home icon */ },
            label = { Text("Home") },
            selected = true,
            onClick = { /* Navigate */ }
        )
        NavigationBarItem(
            icon = { /* Tasks icon */ },
            label = { Text("Tasks") },
            selected = false,
            onClick = { /* Navigate */ }
        )
        NavigationBarItem(
            icon = { /* Stats icon */ },
            label = { Text("Stats") },
            selected = false,
            onClick = { /* Navigate */ }
        )
        NavigationBarItem(
            icon = { /* Profile icon */ },
            label = { Text("Profile") },
            selected = false,
            onClick = { /* Navigate */ }
        )
    }
}