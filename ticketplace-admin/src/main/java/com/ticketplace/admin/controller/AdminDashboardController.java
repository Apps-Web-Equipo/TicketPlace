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

    @GetMapping("/dashboard-estadisticas")
    public String dashboard(Model model) {
        model.addAttribute("currentPage", "dashboard-estadisticas");
//        model.addAttribute("totalUsuarios", usuarioService.listarTodos().size());
//        model.addAttribute("totalEventos", eventoService.listarTodos().size());
//        model.addAttribute("totalLugares", lugarService.listarTodos().size());
//        model.addAttribute("ultimosEventos", eventoService.listarTodos());
        return "admin/dashboard-estadisticas";
    }

    // 2. Ruta para la pantalla de Eventos
    @GetMapping("/dashboard-eventos")
    public String eventos(Model model) {
        model.addAttribute("currentPage", "dashboard-eventos");

        return "admin/dashboard-eventos";
    }

    // 3. Ruta para crear evento
    @GetMapping("/crearEvento")
    public String crearEvento(Model model) {
        model.addAttribute("currentPage", "crearEvento");
        return "admin/crearEvento";
    }

    // 3. Ruta para crear evento - seccion definir boletos
    @GetMapping("/crearEvento-boletos")
    public String crearEventoBoletos(Model model) {
        model.addAttribute("currentPage", "crearEvento-boletos");
        return "admin/crearEvento-boletos";
    }
}
