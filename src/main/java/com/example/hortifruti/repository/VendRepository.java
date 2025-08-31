package com.example.hortifruti.repository;

import com.example.hortifruti.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface VendRepository extends JpaRepository<Venda, Long> {
    List<Venda> findByData(LocalDate data);
    List<Venda> findByClienteContainingIgnoreCase(String cliente);
}