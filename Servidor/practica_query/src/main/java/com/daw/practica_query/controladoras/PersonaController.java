package com.daw.practica_query.controladoras;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.daw.practica_query.services.PersonaService;

@Controller
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public String todasLasPersonas(Model model) {
        model.addAttribute("lista_personas", this.personaService.listarPersonas());
        return "lista_personas";
    }
    @GetMapping ("/sevilla")
    public String personasDeSevilla(Model model) {
        
        model.addAttribute("lista_personas", this.personaService.listarPersonasPorCiudad("Sevilla"));
        return "lista_personas";
    }
    @GetMapping ("/madrid")
    public String personasDeMadrid(Model model) {

        model.addAttribute("lista_personas", this.personaService.listarPersonasPorCiudad("Madrid"));
        return "lista_personas";
    }
    
    @GetMapping ("/nosevilla32")
    public String personasNoDeSevillaY32(Model model) {

        model.addAttribute("lista_personas", this.personaService.listarPersonasPorNoCiudadYEdad("Madrid", 32));
        return "lista_personas";
    }

}
