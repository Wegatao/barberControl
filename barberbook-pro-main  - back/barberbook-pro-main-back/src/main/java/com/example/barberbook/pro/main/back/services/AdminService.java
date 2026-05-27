package com.example.barberbook.pro.main.back.services;

import com.example.barberbook.pro.main.back.models.Usuario;
import com.example.barberbook.pro.main.back.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired private UsuarioRepository usuarioRepository;

    public String promoverParaAdmin(Long usuarioId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        
        // Aqui você pode adicionar uma lógica de 'Role' ou cargo
        // Exemplo: usuario.setRole("ADMIN");
        // usuarioRepository.save(usuario);
        
        return "Usuário " + usuario.getNome() + " promovido a administrador.";
    }
}