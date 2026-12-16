package com.jr.arenagg.controller;

import com.jr.arenagg.model.Equipo;
import com.jr.arenagg.model.Partida;
import com.jr.arenagg.model.Torneo;
import com.jr.arenagg.service.EquipoService;
import com.jr.arenagg.service.PartidaService;
import com.jr.arenagg.service.TorneoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/partidas")
public class PartidaVistaController {

    private PartidaService partidaService;
    private EquipoService equipoService;
    private TorneoService torneoService;

    public PartidaVistaController(PartidaService partidaService, EquipoService equipoService, TorneoService torneoService){
        this.partidaService = partidaService;
        this.equipoService = equipoService;
        this.torneoService = torneoService;
    }

    //LISTA
    @GetMapping
    public String lista(Model model){
        model.addAttribute("partidas", partidaService.traerTodos());
        return "partidas/lista";
    }

    //FORMULARIO VACÍO
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("partida", new Partida());
        model.addAttribute("equipo_local", equipoService.traerTodos());
        model.addAttribute("equipo_visitante", equipoService.traerTodos());
        model.addAttribute("torneo", torneoService.traerTodos());

        return "partidas/formulario";
    }

    //FORMULARIO CON DATOS
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model){
        return partidaService.traerUno(id)
                .map(partida -> {
                    model.addAttribute("partida", partida);
                    model.addAttribute("equipo_local", equipoService.traerTodos());
                    model.addAttribute("equipo_visitante", equipoService.traerTodos());
                    model.addAttribute("torneo", torneoService.traerTodos());
                    return "partidas/formulario";
                })
                .orElse("redirect:/partidas");
    }

    //GUARDAR (crear o actualizar)
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Partida partida){
        partidaService.guardar(partida);
        return "redirect:/partidas";
    }

    //ELIMINAR
    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id){
        partidaService.eliminar(id);
        return "redirect:/partidas";
    }
}
