package com.ticketplace.admin.controller;

import com.ticketplace.admin.service.LugarService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/lugares")
public class AdminLugarController {

    private final LugarService lugarService;

    public AdminLugarController(LugarService lugarService) {
        this.lugarService = lugarService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("currentPage", "lugares");
        model.addAttribute("lugares", lugarService.listarTodos());
        return "admin/lugares/listar";
    }
}
