package com.example.barberbook.pro.main.back.dtos.usuario;

import lombok.Data;

@Data
public class UsuarioRequestDTO {
    private String nome;
    private String login;
    private String email;
    private String senha;
    private String telefone;
}