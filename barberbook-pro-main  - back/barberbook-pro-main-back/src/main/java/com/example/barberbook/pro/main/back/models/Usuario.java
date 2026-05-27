package com.example.barberbook.pro.main.back.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do usuario
    @Column(nullable = false)
    private String nome;

    // Nome de usuario
    @Column(unique = true, nullable = false)
    private String login;

    // email do usuario
    @Column(unique = true, nullable = false)
    private String email;

    // senha do usuario
    @Column(nullable = false)
    private String senha;

    @Column(nullable = false, unique = true, length = 11)
    private String telefone;
}