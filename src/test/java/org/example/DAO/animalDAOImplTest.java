package org.example.DAO;

import org.junit.jupiter.api.Test;

class animalDAOImplTest {

    @Test
    void findAll() {
        AnimalDAO dao = new animalDAOImpl();
        System.out.println(dao.findAll());
    }

    @Test
    void findById() {
        AnimalDAO dao = new animalDAOImpl();
        // AnimalDAO animal2 = dao.findById(2);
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