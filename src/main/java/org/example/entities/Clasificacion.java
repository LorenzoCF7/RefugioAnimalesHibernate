package org.example.entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="clasificaciones") // optativo
public class Clasificacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;

    @ManyToMany(mappedBy = "clasificaciones")
    private Set<Animal> animal = new HashSet<>();

    public Clasificacion() {}
    public Clasificacion(String nombre) {
        this.nombre = nombre;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Set<Animal> getAnimal() {
        return animal;
    }

    public void setAnimal(Set<Animal> animal) {
        this.animal = animal;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Agregar un animal
    public void addAnimal(Animal a) {
        this.animal.add(a);
        a.getClasificaciones().add(this);
    }

    // Quitar un animal
    public void removeAnimal(Animal a) {
        this.animal.remove(a);
        a.getClasificaciones().remove(this);
    }
}
