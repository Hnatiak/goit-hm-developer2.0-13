package org.example.service;

import org.example.dao.TicketDao;
import org.example.entity.Ticket;

public class TicketServiceImpl implements TicketService {

    private final TicketDao ticketDao;

    public TicketServiceImpl(TicketDao ticketDao) {
        this.ticketDao = ticketDao;
    }

    @Override
    public void create(Ticket ticket) {
        
        if (ticket.getClient() == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }

        if (ticket.getFromPlanet() == null || ticket.getToPlanet() == null) {
            throw new IllegalArgumentException("Planet cannot be null");
        }

        ticketDao.create(ticket);
    }

    @Override
    public Ticket getById(Long id) {
        return ticketDao.getById(id);
    }

    @Override
    public void delete(Long id) {
        ticketDao.delete(id);
    }
}