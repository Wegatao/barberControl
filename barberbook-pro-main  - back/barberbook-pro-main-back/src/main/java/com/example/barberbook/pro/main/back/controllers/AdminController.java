package com.example.barberbook.pro.main.back.controllers;

import com.example.barberbook.pro.main.back.services.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Exemplo: Promoção direta de um usuário para Administrador
    @PostMapping("/promover/{usuarioId}")
    public ResponseEntity<String> promoverParaAdmin(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(adminService.promoverParaAdmin(usuarioId));
    }
}