package org.example.dao;

import org.example.HibernateUtil;
import org.example.entity.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClientDaoImpl implements ClientDao {

    @Override
    public Long create(Client client) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getInstance().openSession()) {
            tx = session.beginTransaction();

            session.save(client);

            tx.commit();
            return client.getId();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public Client getById(Long id) {
        try (Session session = HibernateUtil.getInstance().openSession()) {
            return session.get(Client.class, id);
        }
    }

    @Override
    public void delete(Long id) {
        Transaction tx = null;

        try (Session session = HibernateUtil.getInstance().openSession()) {
            tx = session.beginTransaction();

            Client client = session.get(Client.class, id);
            if (client != null) {
                session.remove(client);
            }

            tx.commit();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
    }
}
