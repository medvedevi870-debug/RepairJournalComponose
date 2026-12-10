package com.example.repairjournalcomponose.data

import kotlinx.coroutines.flow.Flow

class TicketRepository(private val dao: TicketDao) {
    val allTickets: Flow<List<Ticket>> = dao.getAll()
    suspend fun getTicket(id: Long) = dao.getById(id)
    suspend fun save(ticket: Ticket) = dao.upsert(ticket)
    suspend fun delete(ticket: Ticket) = dao.delete(ticket)
}