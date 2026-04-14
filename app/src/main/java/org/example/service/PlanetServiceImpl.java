package org.example.service;

import org.example.dao.PlanetDao;
import org.example.entity.Planet;

public class PlanetServiceImpl implements PlanetService {

    private final PlanetDao planetDao;

    public PlanetServiceImpl(PlanetDao planetDao) {
        this.planetDao = planetDao;
    }

    @Override
    public void create(Planet planet) {
        if (planet.getId() == null || !planet.getId().matches("[A-Z0-9]+")) {
            throw new IllegalArgumentException("Invalid planet id");
        }

        if (planet.getName() == null || planet.getName().isEmpty()) {
            throw new IllegalArgumentException("Invalid planet name");
        }

        planetDao.create(planet);
    }

    @Override
    public Planet getById(String id) {
        return planetDao.getById(id);
    }

    @Override
    public void delete(String id) {
        planetDao.delete(id);
    }
}