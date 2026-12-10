package com.example.libreofficeandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Slideshow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { OfficeHome() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficeHome() {
    var message by remember { mutableStateOf("LibreOfficeKit native engine integration is the next milestone.") }
    MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF246BFD))) {
        Scaffold(topBar = { TopAppBar(title = { Text("LibreOffice Android") }) }) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF172B4D)), shape = RoundedCornerShape(20.dp)) {
                        Column(Modifier.padding(20.dp)) {
                            Text("Your workspace", color = Color.White, fontSize = 24.sp)
                            Text("Office tools for Android", color = Color.White)
                        }
                    }
                }
                item { Text("Applications", style = MaterialTheme.typography.titleLarge) }
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        listOf("Writer" to Icons.Default.Description, "Calc" to Icons.Default.TableChart, "Impress" to Icons.Default.Slideshow).forEach { (name, icon) ->
                            Card(Modifier.weight(1f), onClick = { message = "$name editor will be powered by LibreOfficeKit after native integration." }) {
                                Column(Modifier.padding(12.dp)) { Icon(icon, null); Text(name) }
                            }
                        }
                    }
                }
                item {
                    Card { Column(Modifier.padding(16.dp)) {
                        Text("Project status", style = MaterialTheme.typography.titleMedium)
                        Text(message)
                        Text("Starter UI 0.1.0 - not yet a full Office editor", color = Color.Gray, fontSize = 12.sp)
                    } }
                }
            }
        }
    }
}
