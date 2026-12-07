package com.daw.gestion_examen.servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.daw.gestion_examen.modelos.Empadronamiento;
import com.daw.gestion_examen.repositorios.EmpadronamientoRepository;

@Service 
public class EmpadronamientoService {

    private final EmpadronamientoRepository empadronamientoRepository;

    public EmpadronamientoService(EmpadronamientoRepository empadronamientoRepository) {
        this.empadronamientoRepository = empadronamientoRepository;
    }

    public List<Empadronamiento> listarTodas() {
        return empadronamientoRepository.findAll();
    }

    public Optional<Empadronamiento> buscarPorId(Long id) {
        return empadronamientoRepository.findById(id);
    }

    public Empadronamiento guardar(Empadronamiento actividad) {
        return empadronamientoRepository.save(actividad);
    }

    public void eliminar(Long id) {
        empadronamientoRepository.deleteById(id);
    }

}
