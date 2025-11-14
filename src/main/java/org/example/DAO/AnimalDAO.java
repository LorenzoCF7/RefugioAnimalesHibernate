package org.example.DAO;


import org.example.entities.Animal;

import java.util.List;

/**
 * DAO (Data Access Object)
 *
 * Create / Read / Update / Delete
 */
public interface AnimalDAO {


    /**
     *
     * @return todos los empleados
     */
    List<Animal> findAll();

    //@return devuelve un empleado por un id concreto
     Animal findById(Integer id);

     //@return devuelve más de un empleado por nombre
    List<Animal> findByNombre(String nombre);

    // Inserta un nuevo registro
    Animal create(Animal animal);

    // Actualizar
    Animal update (Animal animal);

    /**
     *
     * @param id
     * @return borra un id concreto
     */
    boolean deleteById (Integer id);
}
