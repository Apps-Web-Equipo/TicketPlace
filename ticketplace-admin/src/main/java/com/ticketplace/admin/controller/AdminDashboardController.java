package com.ticketplace.admin.controller;

import com.ticketplace.admin.service.EventoService;
import com.ticketplace.admin.service.LugarService;
import com.ticketplace.admin.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    private final UsuarioService usuarioService;
    private final EventoService eventoService;
    private final LugarService lugarService;

    public AdminDashboardController(UsuarioService usuarioService,
                                    EventoService eventoService,
                                    LugarService lugarService) {
        this.usuarioService = usuarioService;
        this.eventoService = eventoService;
        this.lugarService = lugarService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("currentPage", "dashboard");
        model.addAttribute("totalUsuarios", usuarioService.listarTodos().size());
        model.addAttribute("totalEventos", eventoService.listarTodos().size());
        model.addAttribute("totalLugares", lugarService.listarTodos().size());
        model.addAttribute("ultimosEventos", eventoService.listarTodos());
        return "admin/dashboard";
    }
}
