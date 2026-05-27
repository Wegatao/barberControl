package com.example.barberbook.pro.main.back.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "clientes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Cliente {
    //id, data_cadastro, nome_cliente, email_cliente, telefone_cliente, 

    // ID do Cliente
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacionamento 1:1 com Usuário (o cliente tem um login de acesso)
    @OneToOne 
    @JoinColumn(name = "user_id", nullable = false)
    private Usuario usuario;

    private String preferencias; // Ex: prefere barbeiro X, alergia a produtos
    private LocalDate dataCadastro;
}