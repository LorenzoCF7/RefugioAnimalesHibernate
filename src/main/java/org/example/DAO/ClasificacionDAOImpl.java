package org.example.DAO;

import org.example.Util.HibernateUtil;
import org.example.entities.Animal;
import org.example.entities.Clasificacion;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ClasificacionDAOImpl {
    public Clasificacion create(Clasificacion clasificacion) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(clasificacion);
        tx.commit();
        session.close();
        return clasificacion;
    }

    public Clasificacion findById(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Clasificacion clasificacion = session.get(Clasificacion.class, id);
        session.close();
        return clasificacion;
    }

    public Clasificacion darClasificacion(Clasificacion clasificacion, Animal animal) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        clasificacion.getAnimal().add(animal);
        tx.commit();
        session.close();
        return clasificacion;
    }
}
