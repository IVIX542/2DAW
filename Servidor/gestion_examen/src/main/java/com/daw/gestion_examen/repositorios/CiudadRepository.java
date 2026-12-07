package com.daw.gestion_examen.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.daw.gestion_examen.modelos.Ciudad;

public interface CiudadRepository extends JpaRepository<Ciudad, Long> {

}
