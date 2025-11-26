package com.superkookai.navigationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.superkookai.navigationapp.ui.theme.NavigationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavigationAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    //1. NavController: Navigation between composable
                    val navController = rememberNavController()

                    //2. NavHost:
                    // Define the nav graph, start & composable destinations
                    NavHost(
                        navController = navController,
                        startDestination = "first",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        //Define 1st composable destination
                        composable("first") {
                            FirstScreen(navController)
                        }
                        //Define 2nd composable destination
                        composable(
                            "second/{username}?age={age}",
                            //2. Passing a list of arguments
                            arguments = listOf(
                                navArgument("username") {
                                    type = NavType.StringType
                                },
                                navArgument("age") {
                                    type = NavType.StringType
                                    defaultValue = "36"
                                    nullable = true
                                }
                            )
                        ) { backStackEntry ->
                            SecondScreen(navController,
                                backStackEntry.arguments?.getString("username").toString(),
                                age = backStackEntry.arguments?.getString("age").toString())
                        }
                    }

                }
            }
        }
    }
}

@Composable
fun FirstScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Cyan),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("This is the first screen")

        Spacer(Modifier.height(5.dp))

        var enterText by remember { mutableStateOf("") }
        TextField(enterText,
            onValueChange = { enterText = it },
            label = {Text("Enter Your Name")}
        )

        Spacer(Modifier.height(5.dp))

        var enterText2 by remember { mutableStateOf("") }
        TextField(enterText2,
            onValueChange = { enterText2 = it },
            label = {Text("Enter Your Age")}
        )

        Spacer(Modifier.height(5.dp))

        Button({
            //1. Passing enter name as argument
            navController.navigate("second/$enterText?age=$enterText2")
        }) {
            Text("Go to second screen")
        }
    }
}

@Composable
fun SecondScreen(navController: NavController, username: String, age: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Yellow),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("This is the second screen")
        Text("Welcome $username, you are $age years old")

        Spacer(Modifier.height(5.dp))

        Button({
//            navController.navigate("first")
            navController.navigateUp() //Go back to previous screen
        },
            colors = ButtonColors(
                containerColor = Color.Blue,
                contentColor = Color.White,
                disabledContainerColor = Color.LightGray,
                disabledContentColor = Color.Black
            )) {
            Text("Go to first screen")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NavigationAppTheme {
//        FirstScreen(paddingValues = PaddingValues(10.dp))
    }
}