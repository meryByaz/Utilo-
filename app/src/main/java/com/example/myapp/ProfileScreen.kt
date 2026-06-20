package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyappTheme
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.Firebase
import com.google.firebase.database.database


@Composable
fun ProfileScreen(onBack: () -> Unit) {

    var nom       by remember { mutableStateOf("") }
    var prenom    by remember { mutableStateOf("") }
    var studentId by remember { mutableStateOf("") }
    var message   by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val db = FirebaseDatabase.getInstance().reference
    val database = Firebase.database
    val myRef = database.getReference("etudiants")


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightGray)
    ) {
        TopBar(title = "Mon Profil", onBack = onBack)

        Column(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Informations étudiant",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = black
            )


            Spacer(modifier = Modifier.height(8.dp))

            InputField(
                label = "Nom",
                value = nom,
                onValueChange = { nom = it },
                placeholder = ""
            )

            InputField(
                label = "Prénom",
                value = prenom,
                onValueChange = { prenom = it },
                placeholder = ""
            )

            InputField(
                label = "Numéro étudiant",
                value = studentId,
                onValueChange = { studentId = it },
                placeholder = "",
                isNumber = true
            )

            Spacer(modifier = Modifier.height(8.dp))


            Button(
                onClick = {
                    if (nom.isBlank() || prenom.isBlank() || studentId.isBlank()) {
                        message = " Veuillez remplir tous les champs"
                    } else {


                        val student = mapOf(
                            "nom"       to nom,
                            "prenom"    to prenom,
                            "studentId" to studentId
                        )
                        myRef.child("").child(studentId).setValue(student)
                            .addOnSuccessListener {

                                message = " Sauvegardé avec succès!"
                                nom = ""
                                prenom = ""
                                studentId = ""
                            }
                            .addOnFailureListener {

                                message = "❌ Erreur, réessayez"
                            }


                       /* db?.child("etudiants")
                            ?.child(studentId)
                            ?.setValue(student)
                            ?.addOnSuccessListener {

                                message = "✅ Sauvegardé avec succès!"
                                nom = ""
                                prenom = ""
                                studentId = ""
                            }
                            ?.addOnFailureListener {

                                message = "❌ Erreur, réessayez"
                            }*/
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF534AB7)
                ),

            ) {
                Text("Sauvegarder", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }


            if (message.isNotEmpty()) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (message.startsWith("✅")) Color(0xFFEAF3DE) else Color(0xFFFAECE7)
                    ),
                    elevation = CardDefaults.cardElevation(0.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = message,
                        fontSize = 14.sp,
                        color = if (message.startsWith("✅")) Color(0xFF3B6D11) else Color(0xFF993C1D),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}


@Composable
fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isNumber: Boolean = false
) {
    Column {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = black,
            modifier = Modifier.padding(bottom = 6.dp)
        )
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = gray) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = if (isNumber) KeyboardType.Number else KeyboardType.Text
            ),
            colors = TextFieldDefaults.colors(
                focusedContainerColor   = White,
                unfocusedContainerColor = White,
                focusedIndicatorColor   = Color(0xFF534AB7),
                unfocusedIndicatorColor = Color.Transparent
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    MyappTheme {
        ProfileScreen(onBack = {})
    }
}