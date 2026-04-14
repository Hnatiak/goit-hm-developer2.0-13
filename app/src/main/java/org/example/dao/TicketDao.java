package org.example.dao;

import org.example.entity.Ticket;

public interface TicketDao {
    void create(Ticket ticket);
    Ticket getById(Long id);
    void delete(Long id);
}