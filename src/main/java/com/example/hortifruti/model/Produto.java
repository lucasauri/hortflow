package com.example.hortifruti.model;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private double valor200m;  // Valor para caixa de 200m (15 mudas)
    private double valor15m;   // Valor para caixa de 15m
    private int mudasPorCaixa200m = 15;
    private int mudasPorCaixa15m = 1;

    // Construtor padrão necessário para JPA
    public Produto() {}

    public Produto(String nome, double valor200m, double valor15m) {
        this.nome = nome;
        this.valor200m = valor200m;
        this.valor15m = valor15m;
    }
}