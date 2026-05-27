package com.example.barberbook.pro.main.back.services;

import com.example.barberbook.pro.main.back.dtos.profissional.ProfissionalRequestDTO;
import com.example.barberbook.pro.main.back.dtos.profissional.ProfissionalResponseDTO;
import com.example.barberbook.pro.main.back.models.Profissional;
import com.example.barberbook.pro.main.back.models.Usuario;
import com.example.barberbook.pro.main.back.repository.ProfissionalRepository;
import com.example.barberbook.pro.main.back.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfissionalService {

    @Autowired private ProfissionalRepository profissionalRepository;
    @Autowired private UsuarioRepository usuarioRepository;

    public ProfissionalResponseDTO criar(Long usuarioId, ProfissionalRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Profissional profissional = new Profissional();
        profissional.setUsuario(usuario);
        profissional.setEspecialidade(dto.getEspecialidade()); // Exemplo de campo extra
        
        profissionalRepository.save(profissional);

        return converterParaResponse(profissional);
    }

    private ProfissionalResponseDTO converterParaResponse(Profissional profissional) {
        ProfissionalResponseDTO response = new ProfissionalResponseDTO();
        response.setId(profissional.getId());
        response.setNome(profissional.getUsuario().getNome());
        response.setEspecialidade(profissional.getEspecialidade());
        return response;
    }
}