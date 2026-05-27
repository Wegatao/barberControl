package com.example.barberbook.pro.main.back.controllers;

import com.example.barberbook.pro.main.back.dtos.usuario.UsuarioRequestDTO;
import com.example.barberbook.pro.main.back.dtos.usuario.UsuarioResponseDTO;
// import com.example.barberbook.pro.main.back.models.Usuario;
import com.example.barberbook.pro.main.back.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criar(@RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.ok(service.criar(dto));
    }
}