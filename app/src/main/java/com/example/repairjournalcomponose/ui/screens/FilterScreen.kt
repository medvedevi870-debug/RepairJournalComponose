package com.example.repairjournalcomponose.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.repairjournalcomponose.viewmodel.TicketViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterScreen(navController: NavController, viewModel: TicketViewModel) {
    val cat by viewModel.filterCategory.collectAsStateWithLifecycle()
    val prio by viewModel.filterPriority.collectAsStateWithLifecycle()
    val stat by viewModel.filterStatus.collectAsStateWithLifecycle()

    var selCat by remember { mutableStateOf(cat) }
    var selPrio by remember { mutableStateOf(prio) }
    var selStat by remember { mutableStateOf(stat) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Фильтры", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.Close, contentDescription = null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    viewModel.updateFilters(selCat, selPrio, selStat)
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth().padding(16.dp).height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6600)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Применить", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState())) {
            // Категория
            Text("Категория", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                listOf("Все", "Компьютер", "Сеть", "Проектор").forEach { c ->
                    FilterChip(
                        selected = selCat == c,
                        onClick = { selCat = c },
                        label = { Text(c, fontSize = 12.sp) },
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Приоритет
            Text("Приоритет", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                listOf("Все", "Обычный", "Высокий").forEach { p ->
                    FilterChip(
                        selected = selPrio == p,
                        onClick = { selPrio = p },
                        label = { Text(p, fontSize = 12.sp) },
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Статус
            Text("Статус", fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                listOf("Все", "Новая", "В работе", "Выполнена").forEach { s ->
                    FilterChip(
                        selected = selStat == s,
                        onClick = { selStat = s },
                        label = { Text(s, fontSize = 12.sp) },
                        shape = RoundedCornerShape(8.dp)
                    )
                }
            }
        }
    }
}