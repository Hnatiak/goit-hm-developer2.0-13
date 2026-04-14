package org.example.dao;

import org.example.entity.Client;

public interface ClientDao {
    Long create(Client client);
    Client getById(Long id);
    void delete(Long id);
}