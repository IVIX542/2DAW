package com.daw.gestion_examen.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daw.gestion_examen.modelos.Empadronamiento;

public interface EmpadronamientoRepository extends JpaRepository<Empadronamiento, Long> {

}
