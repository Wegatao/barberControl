package com.example.barberbook.pro.main.back.controllers;

// Importações necessárias para o Spring Boot funcionar
import com.example.barberbook.pro.main.back.dtos.cliente.ClienteRequestDTO;
import com.example.barberbook.pro.main.back.dtos.cliente.ClienteResponseDTO;
import com.example.barberbook.pro.main.back.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping("/{usuarioId}")
    public ResponseEntity<ClienteResponseDTO> criarCliente(@PathVariable Long usuarioId, @RequestBody ClienteRequestDTO dto) {
        return ResponseEntity.ok(clienteService.criar(usuarioId, dto));
    }
    
}