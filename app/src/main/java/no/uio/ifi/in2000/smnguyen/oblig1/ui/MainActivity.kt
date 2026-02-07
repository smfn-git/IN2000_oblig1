package no.uio.ifi.in2000.smnguyen.oblig1.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import no.uio.ifi.in2000.smnguyen.oblig1.ui.palindrome.PalindromeScreen
import no.uio.ifi.in2000.smnguyen.oblig1.ui.unitconverter.UnitConverterScreen




class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("Hello")
        enableEdgeToEdge()
        setContent {
            Box(modifier = Modifier.fillMaxSize()){

                val navController = rememberNavController()
                NavHost(
                    navController = navController ,
                    startDestination = "palindrome",
                    builder = {
                    composable("palindrome",){
                        PalindromeScreen(navController)
                    }
                    composable("unitconverter",){
                        UnitConverterScreen(navController)
                    }
                })

            }

        }
    }
}
