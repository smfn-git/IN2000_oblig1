package no.uio.ifi.in2000.smnguyen.oblig1.ui.unitconverter


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import no.uio.ifi.in2000.smnguyen.oblig1.ui.ConverterUnits
import no.uio.ifi.in2000.smnguyen.oblig1.ui.converter


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitConverter(modifier: Modifier = Modifier){
    val options: Array<ConverterUnits> = ConverterUnits.entries.toTypedArray()
    var valgteEnhet = remember { mutableStateOf(options[0]) }
    val keyboardController = LocalSoftwareKeyboardController.current
    var userinput = rememberSaveable { mutableStateOf("") }
    val textFieldState = rememberTextFieldState(valgteEnhet.value.toString())
    val (allowExpanded, setExpanded) = remember { mutableStateOf(false) }
    var expanded = allowExpanded
    var result = if (userinput.value !== "") converter(userinput.value.toInt(), valgteEnhet.value).toString() else ""

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 300.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = userinput.value,
                onValueChange = { newValue ->
                    val filteredValue = newValue.filter { it.isDigit() }
                    userinput.value = filteredValue
                },
                label = { Text(text = "Skriv et tall") },
                placeholder = { Text("") },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Black),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(onDone = { keyboardController?.hide() }),
            )

            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = setExpanded) {

                OutlinedTextField(
                    modifier =
                        Modifier
                            .width(280.dp)
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
                    state = textFieldState,
                    readOnly = true,
                    lineLimits = TextFieldLineLimits.SingleLine,
                    label = { Text("Konverter fra") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = expanded,
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.SecondaryEditable),
                        )
                    },
                    colors = ExposedDropdownMenuDefaults
                        .textFieldColors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent)
                )
                ExposedDropdownMenu(
                    modifier = Modifier
                        .heightIn(max = 280.dp),
                    expanded = expanded,
                    onDismissRequest = { setExpanded(false) },
                ) {
                    options.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option.toString(), style = MaterialTheme.typography.bodyLarge) },
                            onClick = {
                                textFieldState.setTextAndPlaceCursorAtEnd(option.toString())
                                setExpanded(false)
                                valgteEnhet.value = option
                                keyboardController?.hide()
                            },
                            contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                        )
                    }
                }
            }
            OutlinedTextField(
                readOnly = true,
                value = result,
                onValueChange = { },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.Black),
                label = { Text(text = "Konvertert til liter") },
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewUnitConverter(){
    UnitConverter()
}
