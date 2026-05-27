package com.example.barberbook.pro.main.back.dtos.cliente;
import lombok.Data;

@Data
public class ClienteResponseDTO {
    private Long id;
    private String nome;
    private String email;
}