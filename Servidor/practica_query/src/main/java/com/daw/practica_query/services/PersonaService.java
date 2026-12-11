package com.daw.practica_query.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.daw.practica_query.modelos.Persona;
import com.daw.practica_query.modelos.PersonaRepository;

@Service
public class PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaService(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    public List<Persona> listarPersonas() {
        return this.personaRepository.findAll();
    }
    public List<Persona> listarPersonasPorCiudad(String ciudad) {
        // return this.personaRepository.findAll() // lista con todo
        // .stream() // convertimos a stream
        // .filter(p -> ciudad.equals(p.getCiudad())) // si la ciudad coincide con la pasada
        // .toList(); // convertimos a lista

        return this.personaRepository.findByCiudad(ciudad);
    }

    public List<Persona> listarPersonasPorNoCiudadYEdad(String ciudad, Integer edad) {
        return this.personaRepository.findByCiudadNotAndEdad(ciudad, edad);
    }

}
