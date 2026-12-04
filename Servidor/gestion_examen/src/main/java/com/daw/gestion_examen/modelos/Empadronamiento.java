package com.daw.gestion_examen.modelos;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "empadronamientos")
public class Empadronamiento {

    @OneToOne (mappedBy="empadronamiento", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Habitante habitante;

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (length = 150)
    private String direccion;

    @Column
    private LocalDate fecha_alta;

    // --------------------------------------------------------------------------------------------

    public Empadronamiento() {
    }

    public Empadronamiento(String direccion, LocalDate fecha_alta, Habitante habitante, Long id) {
        this.direccion = direccion;
        this.fecha_alta = fecha_alta;
        this.habitante = habitante;
        this.id = id;
    }


    // --------------------------------------------------------------------------------------------
    public Habitante getHabitante() {
        return habitante;
    }

    public void setHabitante(Habitante habitante) {
        this.habitante = habitante;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFecha_alta() {
        return fecha_alta;
    }

    public void setFecha_alta(LocalDate fecha_alta) {
        this.fecha_alta = fecha_alta;
    }


}
