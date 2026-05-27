package com.example.barberbook.pro.main.back.dtos.agendamento;
import lombok.Data;
import java.time.LocalDateTime;

import com.example.barberbook.pro.main.back.enums.StatusAgendamento;

@Data
public class AgendamentoResponseDTO {
    private Long id;
    private String nomeCliente;
    private String nomeProfissional;
    private String nomeServico;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private StatusAgendamento status;
}

