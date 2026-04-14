package org.example.service;

import org.example.entity.Ticket;

public interface TicketService {
    void create(Ticket ticket);
    Ticket getById(Long id);
    void delete(Long id);
}