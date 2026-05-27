package com.example.barberbook.pro.main.back.repository;
import com.example.barberbook.pro.main.back.models.Profissional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfissionalRepository extends JpaRepository<Profissional, Long> {
    
}  