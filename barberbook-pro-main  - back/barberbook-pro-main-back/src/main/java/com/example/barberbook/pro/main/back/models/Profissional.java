package com.example.barberbook.pro.main.back.models;

import jakarta.persistence.*; // Essa biblioteca é para Poder conectar/Manipular o banco de dados
import lombok.*; //  Me ajuda a usar os Get E Set
import java.time.LocalTime;

@Entity //Jakarta!
@Table(name = "profissionais") // jakarta
@Getter/*Lombok */ @Setter/*Lombok */  @NoArgsConstructor  @AllArgsConstructor /*Para contruri a Classe*/

public class Profissional {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne 
    @JoinColumn(name = "user_id", nullable = false)
    private Usuario usuario;

    private String especialidade;
    private LocalTime horarioInicio; // Ex: 08:00
    private LocalTime horarioFim;    // Ex: 18:00
    private Integer duracaoIntervaloAlmoco; // Minutos de descanso
}