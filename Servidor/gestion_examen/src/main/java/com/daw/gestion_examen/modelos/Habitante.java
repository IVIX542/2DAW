package com.daw.gestion_examen.modelos;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "habitantes")
public class Habitante {

    @ManyToMany // relación n a n
    @JoinTable (
        name = "habitantes_profesiones",
        joinColumns = @JoinColumn (name = "habitante_id"),
        inverseJoinColumns = @JoinColumn (name = "profesion_id")
    )
    private Set<Profesion> profesiones = new HashSet<>(); // set de profesiones

    @OneToOne (mappedBy="habitante", cascade = CascadeType.ALL, fetch = FetchType.LAZY) // relación 1 a 1
    private Ciudad ciudad;

    @OneToOne (mappedBy="habitante", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Empadronamiento empadronamiento;

    // --------------------------------------------------------------------------------------------
    @Id // Identificar id
    @GeneratedValue (strategy = GenerationType.IDENTITY) // Valor autoincremental
    private Long habitante_id;

    @Column ( length = 100) // Columna con longitud = 100
    private String nombre;

    @Column ( length = 100)
    private String apellidos;

    @Column (nullable = false) // columna no nullable
    private LocalDate fecha_nacimiento;

    // --------------------------------------------------------------------------------------------

    public Habitante() {
    }

    public Habitante(String apellidos, Ciudad ciudad, LocalDate fecha_nacimiento, Long habitante_id, String nombre) {
        this.apellidos = apellidos;
        this.ciudad = ciudad;
        this.fecha_nacimiento = fecha_nacimiento;
        this.habitante_id = habitante_id;
        this.nombre = nombre;
    }

    // --------------------------------------------------------------------------------------------

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

    public Long getId() {
        return habitante_id;
    }

    public void setId(Long habitante_id) {
        this.habitante_id = habitante_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public Empadronamiento getEmpadronamiento() {
        return empadronamiento;
    }

    public void setEmpadronamiento(Empadronamiento empadronamiento) {
        this.empadronamiento = empadronamiento;
    }

    public Set<Profesion> getProfesiones() {
        return profesiones;
    }

    public void setProfesiones(Set<Profesion> profesiones) {
        this.profesiones = profesiones;
    }


}
