package org.example.dao;

import org.example.entity.Planet;

public interface PlanetDao {
    void create(Planet planet);
    Planet getById(String id);
    void delete(String id);
}