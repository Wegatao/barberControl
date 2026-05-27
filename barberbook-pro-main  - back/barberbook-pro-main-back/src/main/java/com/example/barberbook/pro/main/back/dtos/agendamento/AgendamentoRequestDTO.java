package com.example.barberbook.pro.main.back.dtos.agendamento;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AgendamentoRequestDTO {
    private Long clienteId;
    private Long profissionalId;
    private Long servicoId;
    private LocalDateTime dataHoraInicio;
}