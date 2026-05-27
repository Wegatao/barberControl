package com.example.barberbook.pro.main.back.controllers;

import com.example.barberbook.pro.main.back.dtos.profissional.ProfissionalRequestDTO;
import com.example.barberbook.pro.main.back.dtos.profissional.ProfissionalResponseDTO;
import com.example.barberbook.pro.main.back.services.ProfissionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profissionais")
public class ProfissionalController {

    @Autowired
    private ProfissionalService profissionalService;

    // Vincula um Usuário (já existente) ao papel de Profissional
    @PostMapping("/{usuarioId}")
    public ResponseEntity<ProfissionalResponseDTO> criarProfissional(
            @PathVariable Long usuarioId, 
            @RequestBody ProfissionalRequestDTO dto) {
        return ResponseEntity.ok(profissionalService.criar(usuarioId, dto));
    }
}