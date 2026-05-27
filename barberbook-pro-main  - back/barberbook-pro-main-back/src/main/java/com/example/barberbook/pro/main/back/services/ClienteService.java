package com.example.barberbook.pro.main.back.services;

import com.example.barberbook.pro.main.back.dtos.cliente.ClienteRequestDTO;
import com.example.barberbook.pro.main.back.dtos.cliente.ClienteResponseDTO;
import com.example.barberbook.pro.main.back.models.Cliente;
import com.example.barberbook.pro.main.back.models.Usuario;
import com.example.barberbook.pro.main.back.repository.ClienteRepository;
import com.example.barberbook.pro.main.back.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public ClienteResponseDTO criar(Long usuarioId, ClienteRequestDTO dto) {
        // 1. Busca o Usuario pelo ID (para garantir que ele existe)
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com ID: " + usuarioId));

        // 2. Cria o objeto Cliente e vincula ao Usuario
        Cliente cliente = new Cliente();
        cliente.setUsuario(usuario);
        // Exemplo de campo extra que você pode ter no Cliente:
        // cliente.setDataNascimento(dto.getDataNascimento());

        // 3. Salva no banco
        Cliente clienteSalvo = clienteRepository.save(cliente);

        // 4. Converte para o DTO de resposta
        return converterParaResponse(clienteSalvo);
    }

    private ClienteResponseDTO converterParaResponse(Cliente cliente) {
        ClienteResponseDTO response = new ClienteResponseDTO();
        response.setId(cliente.getId());
        response.setNome(cliente.getUsuario().getNome());
        response.setEmail(cliente.getUsuario().getEmail());
        return response;
    }
}