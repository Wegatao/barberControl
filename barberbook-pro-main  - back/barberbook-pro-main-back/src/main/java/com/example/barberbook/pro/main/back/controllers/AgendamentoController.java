package com.example.barberbook.pro.main.back.controllers;

import com.example.barberbook.pro.main.back.dtos.agendamento.AgendamentoRequestDTO;
import com.example.barberbook.pro.main.back.dtos.agendamento.AgendamentoResponseDTO;
import com.example.barberbook.pro.main.back.services.AgendamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    @Autowired
    private AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoResponseDTO> criarAgendamento(@RequestBody AgendamentoRequestDTO dto) {
        return ResponseEntity.ok(agendamentoService.agendar(dto));
    }

    @GetMapping("/profissional/{profissionalId}")
    public ResponseEntity<List<AgendamentoResponseDTO>> listarPorProfissional(@PathVariable Long profissionalId) {
        return ResponseEntity.ok(agendamentoService.listarPorProfissional(profissionalId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<AgendamentoResponseDTO> atualizarStatus(@PathVariable Long id, @RequestBody String novoStatus) {
        return ResponseEntity.ok(agendamentoService.atualizarStatus(id, novoStatus));
    }
}