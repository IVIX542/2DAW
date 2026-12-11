package com.daw.practica_query.modelos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface PersonaRepository extends JpaRepository<Persona, Long> {

    // query methods
    List<Persona> findByCiudad(String ciudad);

    List<Persona> findByCiudadNotAndEdad(String nombre, Integer edad);
}
