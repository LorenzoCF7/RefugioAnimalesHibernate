package com.example.entities;

import org.example.Util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.Test;

public class animalTest {

    @Test
    void createTablesTest(){
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();

        // animal animal = new animal("martin", "martin@email", null, 2000);
        // animal animal2 = new animal("marina", "marina@email", null, 3000);

        // transaccion
        session.beginTransaction();

        // guarda en mi bbdd
        // session.persist(animal);
        // session.persist(animal2);

        // commiteamos la transacción
        session.getTransaction().commit();

        session.close();
        sessionFactory.close();


    }

    @Test
    void createTables2Test(){

    }
}
