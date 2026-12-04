package com.daw.gestion_examen.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.daw.gestion_examen.modelos.Ciudad;
import com.daw.gestion_examen.repositorios.CiudadRepository;

@Service 
public class CiudadService {
    private final CiudadRepository ciudadRepository;

    public CiudadService(CiudadRepository ciudadRepository) {
        this.ciudadRepository = ciudadRepository;
    }

    public List<Ciudad> listarTodas() {
        return ciudadRepository.findAll();
    }

    public Optional<Ciudad> buscarPorId(Long id) {
        return ciudadRepository.findById(id);
    }

    public Ciudad guardar(Ciudad ciudad) {
        return ciudadRepository.save(ciudad);
    }

    public void eliminar(Long id) {
        ciudadRepository.deleteById(id);
    }

}
