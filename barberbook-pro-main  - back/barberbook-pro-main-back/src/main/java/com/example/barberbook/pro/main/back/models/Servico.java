package com.example.barberbook.pro.main.back.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "servicos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private Double preco;
    
    // Essencial para o cálculo de tempo no agendamento
    private Integer duracaoMinutos; 
    
    private String descricao;
}