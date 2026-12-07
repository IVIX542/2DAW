package com.daw.gestion_examen.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.daw.gestion_examen.modelos.Profesion;
import com.daw.gestion_examen.repositorios.ProfesionRepository;


@Repository 
public class ProfesionService {
private final ProfesionRepository profesionRepository;

    public ProfesionService(ProfesionRepository profesionRepository) {
        this.profesionRepository = profesionRepository;
    }

    public List<Profesion> listarTodas() {
        return profesionRepository.findAll();
    }

    public Optional<Profesion> buscarPorId(Long id) {
        return profesionRepository.findById(id);
    }

    public Profesion guardar(Profesion actividad) {
        return profesionRepository.save(actividad);
    }

    public void eliminar(Long id) {
        profesionRepository.deleteById(id);
    }
}
