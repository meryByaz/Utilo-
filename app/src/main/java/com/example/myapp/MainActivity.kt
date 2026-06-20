package com.example.myapp


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyappTheme



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyappTheme {
                AppRoot()

                }
            }
        }
    }
enum class Screen { Home, Calculator, Unit,Profile}

@Composable
fun AppRoot(){
    var currentScreen by remember {  mutableStateOf(Screen.Home) }
    when (currentScreen) {
        Screen.Home -> HomeScreen(onNavigate = {currentScreen = it})
        Screen.Calculator -> CalculatorScreen(onBack = {currentScreen = Screen.Home})
        Screen.Unit -> UnitScreen(onBack = {currentScreen = Screen.Home})
        Screen.Profile -> ProfileScreen(onBack = { currentScreen = Screen.Home })
    }
}
val lightGray = Color(0xFFF5F5F0)
val White = Color(0xFFFFFFFF)
val offWhite = Color(0xFFF1EFE8)
val lightBlue = Color(0xFFE6F1FB)
val lightPurple= Color(0xFFEEEDFE)
val black= Color(0xFF1A1A1A)
val gray = Color(0xFF888780)
val blue = Color(0xFF185FA5)
val darkGray = Color(0xFF444441)



@Composable
fun HomeScreen(onNavigate: (Screen) -> Unit){
    Column(
        modifier = Modifier.fillMaxSize().background(lightGray).verticalScroll(rememberScrollState()).padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(text="Utilo",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = black
        )
        Text(
            text ="2 outils · choisissez-en un pour commencer",
            fontSize = 14.sp,
            color = gray,
            modifier = Modifier.padding(top=4.dp, bottom=36.dp)
        )
        ToolCard(
            title = "Mon Profil",
            description = "Enregistrez vos informations étudiant",
            tag = "profil",
            icon = lightPurple,
            textColor = Color(0xFF534AB7),
            iconContent = { Text("👤", fontSize = 22.sp) },
            onClick = { onNavigate(Screen.Profile) }
        )
        Spacer(modifier = Modifier.height(16.dp))
        ToolCard(title = "Calculatrice",
            description ="Opérations arithmétiques de base",
            tag = "arithmétique",
            icon = lightBlue,
            textColor = blue,
            iconContent = {Text("\uD83E\uDDEE", fontSize = 22.sp)} ,
            onClick = {onNavigate(Screen.Calculator)}
        )

        Spacer(modifier = Modifier.height(16.dp))
        ToolCard(title = "Convertisseur d'unités ",
            description ="Convertissez des unités de longueur, poids, température et volume facilement",
            tag = "conversion",
            icon = lightBlue,
            textColor = blue,
            iconContent = {Text("⚖\uFE0F", fontSize = 22.sp) },
            onClick = {onNavigate(Screen.Unit)}

        )




    }
}
// Ce composant prend en paramètre un titre
// , une description une icône et un onClick
@Composable
fun ToolCard(
    title: String,
    description: String,
    tag: String,
    icon: Color,
    textColor: Color,
    iconContent: @Composable ()-> Unit,
    onClick: () -> Unit
){
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(0.dp),
        modifier = Modifier.fillMaxWidth().clickable{onClick()}
    ) {
        Column(modifier = Modifier.padding(20.dp)){
            Box(
               modifier = Modifier.size(52.dp).background(icon,RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                iconContent()
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = black)
            Text(text = description, fontSize = 13.sp, color= gray, modifier = Modifier.padding(top = 4.dp, bottom = 14.dp))
            Box(modifier = Modifier.background(lightBlue, RoundedCornerShape(20.dp)).padding(horizontal = 12.dp, vertical = 4.dp))
            {
                Text(text= tag, fontSize = 12.sp, color = textColor)
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyappTheme {
        AppRoot()


    }
}