package com.example.barberbook.pro.main.back.dtos.servico;
import lombok.Data;

@Data
public class ServicoResponseDTO {
    private Long id;
    private String nome;
    private Double preco;
    private Integer duracaoMinutos;
    private String descricao;
}