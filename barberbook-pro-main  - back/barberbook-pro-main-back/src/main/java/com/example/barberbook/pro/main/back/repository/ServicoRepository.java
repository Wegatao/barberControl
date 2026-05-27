package com.example.barberbook.pro.main.back.repository;

import com.example.barberbook.pro.main.back.models.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {
}