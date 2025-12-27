package com.elipese.notemap

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.elipese.notemap.ui.theme.NoteMapTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NoteMapTheme {
                val navController = rememberNavController()
                val startDestination = ScreenNavDestinations.NOTES

                var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }

                Scaffold(
                    bottomBar = {
                        NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                            ScreenNavDestinations.entries.forEachIndexed { index, destination ->
                                NavigationBarItem(
                                    selected = selectedDestination == index,
                                    onClick = {
                                        navController.navigate(route = destination.route)
                                        selectedDestination = index
                                    },
                                    icon = {
                                        Icon(
                                            destination.icon,
                                            destination.description
                                        )
                                    },
                                    label = { Text(destination.label) }
                                )
                            }
                        }
                    }
                ) { contentPadding ->
                    // 传递导航控制器和起始目的地，设置 NotesAppNavHost
                    NotesAppNavHost(
                        navController,
                        startDestination,
                        modifier = Modifier.padding(contentPadding)
                    )
                }
            }
        }
    }
}
val charPool: List<Char> = ('a'..'z') + ('A'..'Z') + ('0'..'9')
fun randomString(length: Int) = (1..length)
        .map { Random.nextInt(0, charPool.size).let { charPool[it] } }
        .joinToString("")


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun NotesScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Notes",
        modifier = modifier
    )
}

@Composable
fun JournalScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Journal",
        modifier = modifier
    )
}


@Composable
fun StatisticsScreen(modifier: Modifier = Modifier) {
    Text(
        text = "Statistics",
        modifier = modifier
    )
}

@Composable
fun NotesAppNavHost(
    navController: NavHostController,
    startDestination: ScreenNavDestinations,
    modifier: Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route
    ) {
        ScreenNavDestinations.entries.forEach { destination ->
            composable(destination.route) {
                when(destination) {
                    ScreenNavDestinations.NOTES -> NotesScreen(modifier)
                    ScreenNavDestinations.STATISTICS -> StatisticsScreen(modifier)
                    ScreenNavDestinations.JOURNAL -> JournalScreen(modifier)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavigationBarPreview() {
    val navController = rememberNavController()
    val startDestination = ScreenNavDestinations.NOTES
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.ordinal) }
    Scaffold(
        bottomBar = {
            NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                ScreenNavDestinations.entries.forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selectedDestination == index,
                        onClick = {
                            navController.navigate(route = destination.route)
                            selectedDestination = index
                        },
                        icon = {
                            Icon(
                                destination.icon,
                                destination.description
                            )
                        },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { contentPadding ->
        NotesAppNavHost(navController, startDestination, modifier = Modifier.padding((contentPadding)))
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NoteMapTheme {
        Column {
            repeat(10) {
                Greeting(randomString(Random.nextInt(30)))
            }
        }
    }
}