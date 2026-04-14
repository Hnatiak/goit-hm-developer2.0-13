package org.example.service;

import org.example.entity.Planet;

public interface PlanetService {
    void create(Planet planet);
    Planet getById(String id);
    void delete(String id);
}
