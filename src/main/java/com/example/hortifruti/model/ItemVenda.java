package com.example.hortifruti.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "itens_venda")
public class ItemVenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_embalagem", nullable = false)
    private String tipoEmbalagem; // "200m" ou "15m"

    @Column(nullable = false)
    private int quantidade;

    @Column(name = "valor_unitario", nullable = false, precision = 10, scale = 2)
    private double valorUnitario;

    @Column(name = "total_mudas", nullable = false)
    private int totalMudas;

    @Column(name = "total_item", nullable = false, precision = 10, scale = 2)
    private double totalItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venda_id", nullable = false)
    private Venda venda;

    // Construtor padrão (obrigatório para JPA)
    public ItemVenda() {}

    // Construtor completo para criação direta
    public ItemVenda(String tipoEmbalagem, int quantidade, Produto produto, Venda venda) {
        if (!"200m".equals(tipoEmbalagem) && !"15m".equals(tipoEmbalagem)) {
            throw new IllegalArgumentException("Tipo de embalagem inválido. Use '200m' ou '15m'");
        }

        this.tipoEmbalagem = tipoEmbalagem;
        this.quantidade = quantidade;
        this.produto = produto;
        this.venda = venda;

        // Calcula valores automaticamente
        calcularValores();
    }

    // Método para recalcular valores quando necessário
    public void calcularValores() {
        if (produto == null) {
            throw new IllegalStateException("Produto não associado ao item");
        }

        if ("200m".equals(tipoEmbalagem)) {
            this.valorUnitario = produto.getValor200m();
            this.totalMudas = quantidade * produto.getMudasPorCaixa200m();
        } else {
            this.valorUnitario = produto.getValor15m();
            this.totalMudas = quantidade * produto.getMudasPorCaixa15m();
        }
        this.totalItem = this.valorUnitario * quantidade;
    }

    // Método para atualizar a quantidade e recalcular
    public void atualizarQuantidade(int novaQuantidade) {
        this.quantidade = novaQuantidade;
        calcularValores();
    }
}