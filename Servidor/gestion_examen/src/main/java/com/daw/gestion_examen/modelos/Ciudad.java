package com.daw.gestion_examen.modelos;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.FetchType;

import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "ciudades")
public class Ciudad {

    @OneToOne (mappedBy="ciudad", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    private Habitante habitante;

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column ( length = 100)
    private String nombre;

    @Column ( length = 100)
    private String provincia;

    @Column ( length = 100)
    private String comunidad_autonoma;

    // --------------------------------------------------------------------------------------------
    public Ciudad() {}

    public Ciudad(String comunidad_autonoma, Long id, String nombre, String provincia) {
        this.comunidad_autonoma = comunidad_autonoma;
        this.id = id;
        this.nombre = nombre;
        this.provincia = provincia;
    }

    // --------------------------------------------------------------------------------------------
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getComunidad_autonoma() {
        return comunidad_autonoma;
    }

    public void setComunidad_autonoma(String comunidad_autonoma) {
        this.comunidad_autonoma = comunidad_autonoma;
    }

    public Habitante getHabitante() {
        return habitante;
    }

    public void setHabitante(Habitante habitante) {
        this.habitante = habitante;
    }



    
}
