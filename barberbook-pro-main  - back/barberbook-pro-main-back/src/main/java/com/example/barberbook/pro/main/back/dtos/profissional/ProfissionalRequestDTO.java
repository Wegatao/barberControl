package com.example.barberbook.pro.main.back.dtos.profissional;
import lombok.Data;

@Data
public class ProfissionalRequestDTO {
    private String especialidade;
    private Double comissaoPercentual;
}