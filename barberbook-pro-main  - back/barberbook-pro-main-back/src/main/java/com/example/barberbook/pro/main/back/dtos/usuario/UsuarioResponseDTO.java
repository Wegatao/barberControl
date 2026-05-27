package com.example.barberbook.pro.main.back.dtos.usuario;

import lombok.Data;

@Data
public class UsuarioResponseDTO {
    private Long id;
    private String nome;
    private String login;
    private String email;
    private String telefone;
}