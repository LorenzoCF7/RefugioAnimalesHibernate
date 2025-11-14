package org.example.DAO;

import org.example.Util.HibernateUtil;
import org.example.entities.Animal;
import org.example.entities.Clasificacion;
import org.example.entities.Dueno;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class animalDAOImpl implements AnimalDAO {

    @Override
    public List<Animal> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Animal> animales = session.createQuery("from Animal", Animal.class).list();
        session.close();
        return animales;
    }

    @Override
    public Animal findById(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Animal animal = session.get(Animal.class, id);
        session.close();
        return animal;
    }

    @Override
    public List<Animal> findByNombre(String nombre) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Animal> animales = session.createQuery("from Animal where nombre = :nombre", Animal.class)
                .setParameter("nombre", nombre)
                .list();
        session.close();
        return animales;
    }

    public List<Animal> findEspecie(String especie) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Animal> animales = session.createQuery("from Animal where especie = :especie", Animal.class)
                .setParameter("especie", especie)
                .list();
        session.close();
        return animales;
    }

    @Override
    public Animal create(Animal animal) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(animal);
        tx.commit();
        session.close();
        return animal;
    }

    @Override
    public Animal update(Animal animal) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(animal);
        tx.commit();
        session.close();
        return animal;
    }

    @Override
    public boolean deleteById(Integer id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Animal animal = session.get(Animal.class, id);
        if (animal != null) {
            session.delete(animal);
            tx.commit();
            session.close();
            return true;
        }
        session.close();
        return false;
    }

    public void darClasificacion(Animal animal, Clasificacion clasificacion) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        animal = session.merge(animal);
        clasificacion = session.merge(clasificacion);

        animal.getClasificaciones().add(clasificacion);
        clasificacion.getAnimal().add(animal);

        tx.commit();
        session.close();
    }
}
