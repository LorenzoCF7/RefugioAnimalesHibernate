package org.example.DAO;


import java.util.List;

/**
 * DAO (Data Access Object)
 *
 * Create / Read / Update / Delete
 */
public interface persona {


    /**
     *
     * @return todos los empleados
     */
    List<persona> findAll();

    //@return devuelve un empleado por un id concreto
     persona findById(Integer id);

     //@return devuelve más de un empleado por nombre
    List<persona> findByNombre(String nombre);

    // Inserta un nuevo registro
    persona create(persona persona);

    // Actualizar
    persona  update (persona persona);

    /**
     *
     * @param id
     * @return borra un id concreto
     */
    boolean deleteById (Integer id);
}
