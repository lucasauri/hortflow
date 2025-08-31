package com.example.hortifruti.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
@Table(name = "vendas")
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate data;
    private String cliente;
    private double total;

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itens; // Nome corrigido para "itens" (não "items")


    public Venda() {
        this.total = 0.0;
    }

    // Construtor com parâmetros
    public Venda(LocalDate data, String cliente) {
        this.data = data;
        this.cliente = cliente;
        this.total = 0.0;
    }




}