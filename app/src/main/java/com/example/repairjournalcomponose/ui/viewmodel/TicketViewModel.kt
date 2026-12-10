package com.example.repairjournalcomponose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.repairjournalcomponose.data.Ticket
import com.example.repairjournalcomponose.data.TicketRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TicketViewModel(private val repository: TicketRepository) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _filterCategory = MutableStateFlow("Все")
    val filterCategory: StateFlow<String> = _filterCategory
    private val _filterPriority = MutableStateFlow("Все")
    val filterPriority: StateFlow<String> = _filterPriority
    private val _filterStatus = MutableStateFlow("Все")
    val filterStatus: StateFlow<String> = _filterStatus

    val tickets: StateFlow<List<Ticket>> = combine(
        repository.allTickets,
        _searchQuery, _filterCategory, _filterPriority, _filterStatus
    ) { all, query, cat, prio, stat ->
        all.filter {
            (query.isBlank() || it.title.contains(query, true) || it.cabinet.contains(query, true)) &&
                    (cat == "Все" || it.category == cat) &&
                    (prio == "Все" || it.priority == prio) &&
                    (stat == "Все" || it.status == stat)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateSearch(query: String) { _searchQuery.value = query }
    fun updateFilters(category: String, priority: String, status: String) {
        _filterCategory.value = category
        _filterPriority.value = priority
        _filterStatus.value = status
    }

    fun saveTicket(ticket: Ticket, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.save(ticket)
            onSuccess()
        }
    }

    fun deleteTicket(ticket: Ticket) {
        viewModelScope.launch { repository.delete(ticket) }
    }

    fun getTicketById(id: Long): Flow<Ticket?> = flow {
        emit(repository.getTicket(id))
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}