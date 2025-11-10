package org.example.DAO;

import org.example.Util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class personaDAOImpl implements persona {


    /**
     * @return todos los empleados
     */
    @Override
    public List<persona> findAll() {

        // debemos de abrir la sesión
        Session session = HibernateUtil.getSessionFactory().openSession();

        //HQL (SQL de hibernate)
        List<persona> persona = session.createQuery("from persona", persona.class).list();

        session.close();
        return persona;
    }

    @Override
    public persona findById(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        // objeto que haya en la base de datos con id
        persona persona2 = session.find(persona.class, id);

        session.close();
        return persona2;
    }

    @Override
    public List<persona> findByNombre(String nombre) {
        return List.of();
    }

    @Override
    public persona create(persona persona) {
        return null;
    }

    @Override
    public persona update(persona persona) {
        return null;
    }

    /**
     * @param id
     * @return borra un id concreto
     */
    @Override
    public boolean deleteById(Integer id) {
        return false;
    }
}


