package com.example.barberbook.pro.main.back.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.example.barberbook.pro.main.back.enums.StatusAgendamento;

@Entity
@Table(name = "agendamentos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Agendamento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne @JoinColumn(name = "profissional_id", nullable = false)
    private Profissional profissional;

    @ManyToOne @JoinColumn(name = "servico_id", nullable = false)
    private Servico servico;

    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    
    // Status para controle de fluxo
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAgendamento status; // Ex: PENDENTE, CONCLUIDO, CANCELADO
}