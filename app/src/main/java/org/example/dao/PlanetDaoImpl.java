package org.example.dao;

import org.example.HibernateUtil;
import org.example.entity.Planet;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PlanetDaoImpl implements PlanetDao {

    @Override
    public void create(Planet planet) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getInstance().openSession()) {
            tx = session.beginTransaction();

            session.save(planet);

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }

    @Override
    public Planet getById(String id) {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            return session.get(Planet.class, id);
        }
    }

    @Override
    public void delete(String id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getInstance().openSession()) {
            tx = session.beginTransaction();

            Planet planet = session.get(Planet.class, id);
            if (planet != null) {
                session.remove(planet);
            }

            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}