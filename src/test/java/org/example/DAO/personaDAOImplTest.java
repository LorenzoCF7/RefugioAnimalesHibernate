package org.example.DAO;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class personaDAOImplTest {

    @Test
    void findAll() {
        persona dao = new personaDAOImpl();
        System.out.println(dao.findAll());
    }

    @Test
    void findById() {
        persona dao = new personaDAOImpl();
        persona persona2 = dao.findById(2);
    }

    @Test
    void findByNombre() {
    }

    @Test
    void create() {
    }

    @Test
    void update() {
    }

    @Test
    void deleteById() {
    }
}