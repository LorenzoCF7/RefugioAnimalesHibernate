package com.example.entities;

import org.example.Util.HibernateUtil;
import org.example.entities.persona;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;

public class personaTest {

    @Test
    void createTablesTest(){
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();

        persona persona = new persona("martin", "martin@email", null, 2000);
        persona persona2 = new persona("marina", "marina@email", null, 3000);

        // transaccion
        session.beginTransaction();

        // guarda en mi bbdd
        session.persist(persona);
        session.persist(persona2);

        // commiteamos la transacción
        session.getTransaction().commit();

        session.close();
        sessionFactory.close();


    }

    @Test
    void createTables2Test(){

    }
}
