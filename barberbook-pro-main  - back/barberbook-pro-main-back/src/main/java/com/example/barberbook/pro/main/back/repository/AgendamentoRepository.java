package com.example.barberbook.pro.main.back.repository;

import com.example.barberbook.pro.main.back.models.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    
   List<Agendamento> findByProfissionalId(Long profissionalId);
    List<Agendamento> findByProfissionalIdAndDataHoraInicioLessThanAndDataHoraFimGreaterThan(
            Long profissionalId, LocalDateTime fimNovo, LocalDateTime inicioNovo);
}