package org.example.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="animales") // optativo
public class Animal implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Integer id;

    private String nombre;

    private String especie;

    private Integer edad;

    private String estado;

    private String descripcion;

    // RELACIÓN MANY-TO-ONE (Muchos libros -> un autor)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dueno_id", nullable = true)
    private Dueno dueno; // Este es el campo referenciado en mappedBy de Autor

    // RELACIÓN MANY-TO-MANY (Muchos libros <-> muchos géneros)
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "perro_clasificacion", // Nombre de la tabla intermedia (de unión)
            joinColumns = @JoinColumn(name = "animal_id"), // Columna FK para esta entidad
            inverseJoinColumns = @JoinColumn(name = "clasificacion_id") // Columna FK para la entidad inversa
    )
    private Set<Clasificacion> clasificaciones = new HashSet<>();
    // constructores
    public Animal(){};

    public Dueno getDueno() {
        return dueno;
    }

    public Set<Clasificacion> getClasificaciones() {
        return clasificaciones;
    }

    public void setClasificaciones(Set<Clasificacion> clasificaciones) {
        this.clasificaciones = clasificaciones;
    }

    public Animal(String nombre, String especie, Integer edad, String estado, String descripcion) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.descripcion = descripcion;
        this.estado = estado;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setDueno(Dueno dueno) {
        this.dueno = dueno;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    // Agregar una clasificacion
    public void addClasificacion(Clasificacion c) {
        this.clasificaciones.add(c);
        c.getAnimal().add(this); // sincroniza la relación inversa
    }

    // Quitar una clasificacion
    public void removeClasificacion(Clasificacion c) {
        this.clasificaciones.remove(c);
        c.getAnimal().remove(this); // sincroniza la relación inversa
    }
}
