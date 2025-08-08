package com.example.arapplication

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.NavHost
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.arapplication.ui.screen.ARScreen
import com.example.arapplication.ui.screen.HomeScreen
import com.example.arapplication.ui.theme.ARApplicationTheme
class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ARApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController= rememberNavController()

                        NavHost(
                            navController=navController,
                            startDestination = "home_screen",
                            modifier=Modifier.padding(innerPadding)
                        ){

                            composable("home_screen") {
                                HomeScreen(navController)
                            }
                            composable("ar_screen/{model}") {
                                backStackEntry -> val model = backStackEntry
                                .arguments?.getString("model")?: ""
                                ARScreen(navController, model )
                            }

                        }



                    }
            }
        }
    }
}

