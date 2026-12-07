package com.daw.gestion_examen.controladoras;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.daw.gestion_examen.modelos.Habitante;
import com.daw.gestion_examen.servicios.CiudadService;
import com.daw.gestion_examen.servicios.EmpadronamientoService;
import com.daw.gestion_examen.servicios.HabitanteService;
import com.daw.gestion_examen.servicios.ProfesionService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller 
@RequestMapping ("/habitantes")
public class HabitanteController {
    private final CiudadService ciudadService;
    private final EmpadronamientoService empadronamientoService;
    private final HabitanteService habitanteService;
    private final ProfesionService profesionService;

    public HabitanteController(CiudadService ciudadService, EmpadronamientoService empadronamientoService,
            HabitanteService habitanteService, ProfesionService profesionService) {
        this.ciudadService = ciudadService;
        this.empadronamientoService = empadronamientoService;
        this.habitanteService = habitanteService;
        this.profesionService = profesionService;
    }

    // -------------------------------------------------------------------------------------------

    @GetMapping 
    public String inicio(Model modelo) {
        modelo.addAttribute("Habitantes", habitanteService.listarTodas());
        return "listado-habitantes";
    }

    @GetMapping("/detalle/{id}")
    public String detalle(@PathVariable Long id, Model modelo) {

        if(habitanteService.buscarPorId(id).isEmpty()) {
            return "redirect:/habitantes";
        } else {
            modelo.addAttribute("habitante", habitanteService.buscarPorId(id).get());
        }

        return "detalle-habitante";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model modelo) {
        Habitante habitante = new Habitante();

        return "form-habitante";
    }

    @GetMapping ("/editar/{id}")
    public String editar(@PathVariable Long id, Model modelo) {
        Optional<Habitante> habitante_opt = habitanteService.buscarPorId(id);

        if(habitante_opt.isEmpty()) {
            return "redirect:/habitantes";
        } else {
            modelo.addAttribute("habitante", habitante_opt.get());
        }

        return "form-habitante.html";
    }

    @PostMapping ("/habitantes/guardar")
    public String guardar(Habitante habitante) {
        habitanteService.guardar(habitante);    
    
        return "redirect:/habitantes";
    }

    @PostMapping ("/habitantes/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        Optional<Habitante> habitante_opt = habitanteService.buscarPorId(id);

        Habitante habitante = habitante_opt.get();

        habitanteService.eliminar(id);
    
        return "redirect:/habitantes";
    }
    
}
