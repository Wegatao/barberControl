package com.example.barberbook.pro.main.back.services;

import com.example.barberbook.pro.main.back.dtos.usuario.UsuarioRequestDTO;
import com.example.barberbook.pro.main.back.dtos.usuario.UsuarioResponseDTO;
import com.example.barberbook.pro.main.back.models.Usuario;
import com.example.barberbook.pro.main.back.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {
   
    @Autowired
    private UsuarioRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder; // Injetando o BCrypt
    
    public UsuarioResponseDTO criar(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setLogin(dto.getLogin());
        usuario.setEmail(dto.getEmail());

        // A mágica acontece aqui: A senha nunca é salva como "123"
        String hashSenha = passwordEncoder.encode(dto.getSenha());
        usuario.setSenha(hashSenha);

        usuario.setTelefone(dto.getTelefone());

        Usuario salvo = repository.save(usuario);
        return converterParaResponse(salvo);
    }


    private UsuarioResponseDTO converterParaResponse(Usuario usuario) {
        UsuarioResponseDTO response = new UsuarioResponseDTO();
        response.setId(usuario.getId());
        response.setNome(usuario.getNome());
        response.setLogin(usuario.getLogin());
        response.setEmail(usuario.getEmail());
        response.setTelefone(usuario.getTelefone());
        return response;
    }
}