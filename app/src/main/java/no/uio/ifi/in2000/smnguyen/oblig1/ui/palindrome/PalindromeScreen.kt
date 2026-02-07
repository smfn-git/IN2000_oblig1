package no.uio.ifi.in2000.smnguyen.oblig1.ui.palindrome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PalindromeScreen(navController: NavController){
    PalindromeChecker()
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {
        FilledTonalButton(
            onClick = { navController.navigate("unitconverter")},
            shape = RectangleShape,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp),
        ) {Text(text ="Unit Converter", fontSize = 20.sp)}

    }

}

