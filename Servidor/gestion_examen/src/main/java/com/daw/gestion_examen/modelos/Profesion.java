package com.daw.gestion_examen.modelos;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity 
@Table (name = "profesiones")
public class Profesion {

    @ManyToMany (mappedBy = "profesiones")
    private Set<Habitante> habitante = new HashSet<>();

    // --------------------------------------------------------------------------------------------
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long profesion_id;

    @Column (length = 100)
    private String nombre;

    @Column (length = 100)
    private String descripcion;

    // --------------------------------------------------------------------------------------------

    public Profesion() {
    }

    public Profesion(String descripcion, long profesion_id, String nombre) {
        this.descripcion = descripcion;
        this.profesion_id = profesion_id;
        this.nombre = nombre;
    }

    // --------------------------------------------------------------------------------------------

    public Set<Habitante> getHabitante() {
        return habitante;
    }

    public void setHabitante(Set<Habitante> habitante) {
        this.habitante = habitante;
    }

    public long getProfesion_id() {
        return profesion_id;
    }

    public void setProfesion_id(long profesion_id) {
        this.profesion_id = profesion_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }




}
