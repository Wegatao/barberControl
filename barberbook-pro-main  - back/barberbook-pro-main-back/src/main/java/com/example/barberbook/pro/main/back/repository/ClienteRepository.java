package com.example.barberbook.pro.main.back.repository;

import com.example.barberbook.pro.main.back.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}