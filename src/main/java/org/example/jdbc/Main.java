package org.example.jdbc;

import org.example.DAO.AnimalDAO;
import org.example.DAO.ClasificacionDAOImpl;
import org.example.DAO.DuenoDAOImpl;
import org.example.DAO.animalDAOImpl;
import org.example.Util.HibernateUtil;
import org.example.entities.Animal;
import org.example.entities.Clasificacion;
import org.example.entities.Dueno;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();
        Scanner scanner = new Scanner(System.in);
        int opc = 0, edad, id;
        String nombre, especie, estado, descripcion, dni, email, clasificacionnom;
        Animal existente;
        Animal animal;
        Dueno dueno, existentedueno;
        Clasificacion clasificacion, existentecla;
        List<Animal> lista;
        animalDAOImpl dao = new animalDAOImpl();
        DuenoDAOImpl daodueno = new DuenoDAOImpl();
        ClasificacionDAOImpl daocla = new ClasificacionDAOImpl();

        do {
            System.out.println("\n1.Crear animal");
            System.out.println("2.Actualizar animal");
            System.out.println("3.Eliminar animal");
            System.out.println("4.Listar animals");
            System.out.println("5. Actualizar estado de animal");
            System.out.println("6. Buscar por especie de animal");
            System.out.println("7. Crear persona");
            System.out.println("8. Crear clasificacion");
            System.out.println("9. Dar clasificacion a animal");
            System.out.println("10 Dar dueño a animal");

            System.out.println("15. Salir");
            System.out.println("Introduce una opción: ");
            opc = scanner.nextInt();
            switch (opc) {
                case 1:
                    System.out.println("Introduce el nombre: ");
                    nombre = scanner.next();
                    System.out.println("Introduce el especie: ");
                    especie = scanner.next();
                    System.out.println("Introduce la edad: ");
                    edad = scanner.nextInt();
                    System.out.println("Introduce el estado: ");
                    estado = scanner.next();
                    System.out.println("Introduce el descripcion: ");
                    descripcion = scanner.next();
                    animal = new Animal(nombre, especie, edad, estado, descripcion);
                    dao.create(animal);
                    break;

                case 2:
                    System.out.print("Introduce el ID del animal a actualizar: ");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    existente = dao.findById(id);
                    if (existente != null) {
                        System.out.print("Nuevo nombre: ");
                        existente.setNombre(scanner.nextLine());
                        System.out.print("Nueva especie: ");
                        existente.setEspecie(scanner.nextLine());
                        System.out.print("Nueva edad: ");
                        existente.setEdad(scanner.nextInt());
                        scanner.nextLine();
                        System.out.print("Nueva estado: ");
                        existente.setEstado(scanner.nextLine());
                        System.out.print("Nueva descripción: ");
                        existente.setDescripcion(scanner.nextLine());
                        dao.update(existente);
                        System.out.println("Animal actualizado.");
                    } else {
                        System.out.println("Animal no encontrado.");
                    }
                    break;
                case 3:
                    System.out.print("Introduce el ID del animal a actualizar: ");
                    id = scanner.nextInt();
                    if (dao.deleteById(id)) {
                        System.out.println("Eliminado correctamente.");
                    } else {
                        System.out.println("No se encontró ese ID.");
                    }
                    break;

                case 4:
                    lista = dao.findAll();
                    lista.forEach(a -> System.out.println(a.getId() + " - " + a.getNombre() + " (" + a.getEspecie() + ")"));
                    break;

                case 5:
                    System.out.print("Introduce el ID del animal a actualizar el estado: ");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    existente = dao.findById(id);
                    if (existente != null) {
                        System.out.print("Nuevo estado: ");
                        existente.setEstado(scanner.nextLine());
                        dao.update(existente);
                        System.out.println("Animal actualizado.");
                    } else {
                        System.out.println("Animal no encontrado.");
                    }
                    break;

                case 6:
                    System.out.print("Introduce el nombre de la especie que quieras ver: ");
                    especie = scanner.next();
                    lista = dao.findEspecie(especie);
                    lista.forEach(a -> System.out.println(a.getId() + " - " + a.getNombre() + " (" + a.getEspecie() + ")"));
                    break;

                case 7:
                    scanner.nextLine();
                    System.out.println("Introduce el DNI: ");
                    dni = scanner.nextLine();
                    System.out.println("Introduce el nombre: ");
                    nombre = scanner.nextLine();
                    System.out.println("Introduce la email: ");
                    email = scanner.nextLine();
                    dueno = new Dueno(dni, nombre, email);
                    daodueno.create(dueno);
                    break;

                case 8:
                    scanner.nextLine();
                    System.out.println("Introduce clasificacion: ");
                    clasificacionnom = scanner.nextLine();
                    clasificacion = new Clasificacion(clasificacionnom);
                    daocla.create(clasificacion);
                    break;

                case 9:
                    System.out.print("Introduce el ID del animal a actualizar: ");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    existente = dao.findById(id);
                    if (existente != null) {
                        System.out.print("Introduce el ID de la clasificacion que desee añadir: ");
                        id = scanner.nextInt();
                        existentecla = daocla.findById(id);
                        if (existentecla != null) {
                            dao.darClasificacion(existente, existentecla);
                        }

                    } else {
                        System.out.println("Animal no encontrado.");
                    }
                    break;

                case 10:

                    System.out.print("Introduce el ID del animal a dar dueño: ");
                    id = scanner.nextInt();
                    scanner.nextLine();
                    existente = dao.findById(id);
                    if (existente != null) {
                        System.out.println("Introduce el id del dueño: ");
                        id = scanner.nextInt();
                        existentedueno = daodueno.findById(id);
                        if (existentedueno != null) {
                            existente.setDueno(existentedueno);
                            dao.update(existente);
                        }
                        else {
                            System.out.println("El dueño no existe");
                        }
                    } else {
                        System.out.println("Animal no encontrado.");
                    }


            }
        } while (opc != 15);

    }
}
