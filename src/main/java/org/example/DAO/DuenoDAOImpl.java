package org.example.DAO;

import org.example.Util.HibernateUtil;
import org.example.entities.Dueno;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DuenoDAOImpl {

    public Dueno create(Dueno dueno) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(dueno);
        tx.commit();
        session.close();
        return dueno;
    }

    public Dueno findById(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Dueno dueno = session.get(Dueno.class, id);
        session.close();
        return dueno;
    }
}
