package com.pjasoft.libraryappismael

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.pjasoft.libraryappismael.screens.BookDatailScren
import com.pjasoft.libraryappismael.screens.BookScreen
import com.pjasoft.libraryappismael.screens.CounterScreen
import com.pjasoft.libraryappismael.ui.theme.LibraryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LibraryAppTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    NavHost(
                        startDestination = "books",
                        navController = navController
                    ) {
                        composable(
                            route = "books"
                        ) {
                            BookScreen(innerPadding, navController)
                        }
                        composable(
                            route = "books/{id}",
                            arguments = listOf(
                                navArgument(
                                    name = "id"
                                ){
                                    type = NavType.IntType
                                    nullable = false
                                }
                            )
                        ) {
                                backStack ->
                            val id = backStack.arguments?.getInt("id") ?: 0
                            BookDatailScren(id)
                        }
                        composable(route = "counter"){
                            CounterScreen()
                        }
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

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LibraryAppTheme {
        Greeting("Android")
    }
}