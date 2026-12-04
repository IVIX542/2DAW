package com.daw.gestion_examen.servicios;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.daw.gestion_examen.modelos.Habitante;
import com.daw.gestion_examen.repositorios.HabitanteRepository;

@Service 
public class HabitanteService {
    private final HabitanteRepository habitanteRepository;

    public HabitanteService(HabitanteRepository habitanteRepository) {
        this.habitanteRepository = habitanteRepository;
    }

    public List<Habitante> listarTodas() {
        return habitanteRepository.findAll();
    }

    public Optional<Habitante> buscarPorId(Long id) {
        return habitanteRepository.findById(id);
    }

    public Habitante guardar(Habitante actividad) {
        return habitanteRepository.save(actividad);
    }

    public void eliminar(Long id) {
        habitanteRepository.deleteById(id);
    }
}
