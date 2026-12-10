package com.example.repairjournalcomponose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.repairjournalcomponose.data.AppDatabase
import com.example.repairjournalcomponose.data.TicketRepository
import com.example.repairjournalcomponose.ui.navigation.AppNavigation
import com.example.repairjournalcomponose.ui.theme.RepairJournalComponoseTheme
import com.example.repairjournalcomponose.viewmodel.TicketViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getDatabase(this)
        val repo = TicketRepository(db.ticketDao())
        val viewModel = TicketViewModel(repo)

        setContent {
            RepairJournalComponoseTheme {
                AppNavigation(viewModel)
            }
        }
    }
}