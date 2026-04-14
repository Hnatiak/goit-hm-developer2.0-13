package org.example.service;

import org.example.dao.ClientDao;
import org.example.entity.Client;

public class ClientServiceImpl implements ClientService {

    private final ClientDao clientDao;

    public ClientServiceImpl(ClientDao clientDao) {
        this.clientDao = clientDao;
    }

    @Override
    public Long create(String name) {
        if (name == null || name.length() < 3 || name.length() > 200) {
            throw new IllegalArgumentException("Invalid client name");
        }

        Client client = new Client();
        client.setName(name);

        return clientDao.create(client);
    }

    @Override
    public Client getById(Long id) {
        return clientDao.getById(id);
    }

    @Override
    public void delete(Long id) {
        clientDao.delete(id);
    }
}