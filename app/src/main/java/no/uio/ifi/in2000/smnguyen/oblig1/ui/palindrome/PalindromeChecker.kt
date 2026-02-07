package no.uio.ifi.in2000.smnguyen.oblig1.ui.palindrome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import no.uio.ifi.in2000.smnguyen.oblig1.ui.isPalindrome

@Composable
fun PalindromeChecker(modifier: Modifier = Modifier) {
    val keyboardController = LocalSoftwareKeyboardController.current
    var input by rememberSaveable { mutableStateOf("") }
    var result by remember { mutableStateOf<Boolean?>(null) }
    var feedbackMessage by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.padding(top = 60.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 300.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(
                text = feedbackMessage,
                fontSize = 25.sp, modifier = Modifier.padding(bottom = 50.dp))

            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                label = { Text(text = "Skriv et ord") },
                placeholder = { Text("") },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = Color.Black),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = {
                    result = isPalindrome(input)
                    if (input == "" ) {
                        feedbackMessage = "Obs! Skriv et ord"
                    }
                    else if (result == true) {
                        feedbackMessage = "Det er palindrom"
                    } else {
                        feedbackMessage = "Det er ikke palindrom"
                    }
                    keyboardController?.hide() }),

            )
            FilledTonalButton(
                modifier = Modifier
                    .padding(10.dp),
                onClick = {
                    result = isPalindrome(input)
                    keyboardController?.hide()
                    if (input == "") {
                        feedbackMessage = "Obs! Skriv et ord"
                    }
                    else if (result == true) {
                        feedbackMessage = "Det er palindrom"
                    } else {
                        feedbackMessage = "Det er ikke palindrom"
                    }
                }
            ) { Text(text = "Sjekk om palindrom") }

        }
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewPalindromeChecker(){
    PalindromeChecker()
}