package com.lkssmk.sipustaka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.lkssmk.sipustaka.screen.KategoriScreen
import com.lkssmk.sipustaka.screen.TambahDataScreen
import com.lkssmk.sipustaka.ui.theme.SipustakaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            SipustakaTheme {
                // New polished app shell with TopAppBar + FAB and soft gradient background
                Surface {
                    Scaffold(
                        topBar = {
                            CenterAlignedTopAppBar(
                                title = { Text("Sipustaka", style = MaterialTheme.typography.titleLarge) },
                                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            )
                        },
                        floatingActionButton = {
                            FloatingActionButton(
                                onClick = { navController.navigate("tambah_data") },
                                shape = CircleShape,
                                containerColor = MaterialTheme.colorScheme.primary
                            ) {
                                Text("+", color = MaterialTheme.colorScheme.onPrimary)
                            }
                        }
                    ) { paddingValues ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.background,
                                            MaterialTheme.colorScheme.surface
                                        )
                                    )
                                )
                        ) {
                            NavHost(
                                navController = navController,
                                startDestination = "kategori",
                            ) {
                                composable("kategori") {
                                    KategoriScreen(navController = navController)
                                }
                                composable("tambah_data") {
                                    TambahDataScreen()
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
