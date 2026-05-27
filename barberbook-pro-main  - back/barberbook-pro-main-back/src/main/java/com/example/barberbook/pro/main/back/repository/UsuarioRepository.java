package com.example.barberbook.pro.main.back.repository;

import com.example.barberbook.pro.main.back.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// O JpaRepository já nos dá métodos prontos como save(), findAll(), deleteById()
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Aqui podemos adicionar buscas personalizadas futuramente, como findByEmail
}