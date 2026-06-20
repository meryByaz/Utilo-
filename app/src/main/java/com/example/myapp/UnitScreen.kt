package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyappTheme



enum class UnitCategory { Lenght, Weight, Temperature}
@Composable
fun TopBar(title: String, onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(White)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(lightGray, RoundedCornerShape(50))
                .clickable { onBack() },
            contentAlignment = Alignment.Center
        ) {
            Text("←", fontSize = 18.sp, color = black)
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = black)
    }
}
@Composable
fun UnitScreen(onBack: () -> Unit) {
    var selectedCategory by remember { mutableStateOf(UnitCategory.Lenght)}
    var inputValue by remember { mutableStateOf("")}
    var fromUnit by remember { mutableStateOf("km") }
    var toUnit by remember { mutableStateOf("m") }

    //for reset
    LaunchedEffect(selectedCategory){
        inputValue = ""
        when (selectedCategory){
            UnitCategory.Lenght -> {fromUnit = "km"; toUnit = "m"}
            UnitCategory.Weight -> {fromUnit ="kg"; toUnit="g"}
            UnitCategory.Temperature -> {fromUnit ="°C"; toUnit = "°F"}
        }
    }
    //unite par categorie
    val unitOptions = when (selectedCategory){
        UnitCategory.Lenght -> listOf("km", "m", "cm", "mm")
        UnitCategory.Weight -> listOf("kg", "g", "mg")
        UnitCategory.Temperature -> listOf("°C", "°F")
    }
    //resultat
    val result: String by remember{
        derivedStateOf {
            val amount = inputValue.toDoubleOrNull()
            if (amount == null) "0.00"
            else "%.6f".format(convert(amount, fromUnit, toUnit, selectedCategory))
        }
    }
    Column(modifier = Modifier.fillMaxSize().background(lightGray).verticalScroll(rememberScrollState())
    ){
        TopBar(title="Convertisseur d'unités", onBack = onBack)
        Column(modifier = Modifier.padding(24.dp)){
            //selection de categorie
            CategorySelector(
                selected = selectedCategory,
                onSelect = {selectedCategory = it}
            )
            Spacer(modifier = Modifier.height(20.dp))
            //from card
            UnitInputCard(
                label= "DE",
                selectedUnit = fromUnit,
                onUnitChange = {fromUnit = it},
                unitOptions = unitOptions,
                amount = inputValue,
                onAmountChange = {inputValue = it },
                isInput = true
            )
            Spacer(modifier = Modifier.height(12.dp))
            //buttoon swap
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
                Box(
                    modifier= Modifier.size(44.dp).background(lightPurple, RoundedCornerShape(50)).clickable{
                        val temp = fromUnit
                        fromUnit = toUnit
                        toUnit = temp
                    },
                    contentAlignment = Alignment.Center
                ){
                    Text("⇅", fontSize = 20.sp, color = Color(0xFF534AB7))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            //to card
            UnitInputCard(
                label = "À",
                selectedUnit = toUnit,
                onUnitChange = {toUnit = it },
                unitOptions = unitOptions,
                amount = result,
                onAmountChange = {},
                isInput = false
            )
            Spacer(modifier= Modifier.height(16.dp))




        }

    }

}
@Composable
fun CategorySelector(
    selected: UnitCategory,
    onSelect: (UnitCategory) -> Unit
){
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)){
        listOf(
            UnitCategory.Lenght to "\uD83D\uDCCF Longueur",
            UnitCategory.Temperature to "\uD83C\uDF21\uFE0F Temp",
            UnitCategory.Weight to "⚖\uFE0F Poids"
        ).forEach { (category, label)  ->
            val isSelected = selected == category
            Box(
                modifier = Modifier.background(if (isSelected) Color(0xFF534AB7) else White, RoundedCornerShape(20.dp))
                    .clickable{onSelect(category)}.padding(horizontal = 14.dp, vertical = 8.dp)
            ){
                Text(
                    text = label, fontSize = 13.sp, color = if (isSelected) White else gray, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}
@Composable
fun UnitInputCard(
    label : String,
    selectedUnit: String,
    onUnitChange: (String)-> Unit,
    unitOptions: List<String>,
    amount: String,
    onAmountChange: (String) -> Unit,
    isInput: Boolean
) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = label,
                fontSize = 11.sp,
                color = gray,
                modifier = Modifier.padding(bottom = 10.dp)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                unitOptions.forEach { unit ->
                    Box(
                        modifier = Modifier
                            .background(
                                if (selectedUnit == unit) Color(0xFF534AB7) else lightGray,
                                RoundedCornerShape(10.dp)
                            )
                            .clickable { onUnitChange(unit) }
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = unit,
                            fontSize = 13.sp,
                            fontWeight = if (selectedUnit == unit) FontWeight.Bold else FontWeight.Normal,
                            color = if (selectedUnit == unit) White else gray
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(12.dp))
            if (isInput) {
                TextField(
                    value = amount,
                    onValueChange = onAmountChange,
                    placeholder = {
                        Text("0.00", fontSize = 28.sp, color = Color(0xFFC8C6BE))
                    },
                    textStyle = LocalTextStyle.current.copy(
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = black
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ), modifier = Modifier.fillMaxWidth()
                )
            } else {
                Text(
                    text = amount,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF185FA5),
                    modifier = Modifier.fillMaxWidth().wrapContentWidth(Alignment.End)
                )
            }

        }
    }
}
fun convert(value: Double, from: String,to: String, category: UnitCategory): Double {
    if (from == to) return value
    return when (category) {
        UnitCategory.Lenght -> {
            val inMetre = when (from) {
                "km" -> value *1000.0
                "m" -> value
                "cm" -> value /100.0
                "mm" -> value / 1000.0
                else -> value
            }
            when (to){
                "km" -> inMetre /1000.0
                "m" -> inMetre
                "cm" -> inMetre *100.0
                "mm" -> inMetre *1000.0
                else -> inMetre

            }
        }
        UnitCategory.Temperature -> {
            when {
                from =="°C" && to == "°F" -> value * 9/5 +32
                from == "°F" && to == "°C" -> (value - 32) * 5/9
                else -> value
            }
        }
        UnitCategory.Weight -> {
            val inGrame = when (from) {
                "kg" -> value * 1000.0
                "g" -> value
                "mg" -> value / 1000.0
                else -> value
            }
            when (to){
                "kg" -> inGrame /1000.0
                "g" -> inGrame
                "mg" -> inGrame *1000.0
                else -> inGrame
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    MyappTheme {
        UnitScreen (
            onBack = {}
        )


    }
}
