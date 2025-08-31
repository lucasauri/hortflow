package com.example.hortifruti.controller;

import com.example.hortifruti.model.*;
import com.example.hortifruti.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    @Autowired
    private VendRepository vendaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @PostMapping
    public ResponseEntity<Venda> createVenda(@RequestBody Map<String, Object> payload) {
        LocalDate data = LocalDate.parse(payload.get("data").toString());
        String cliente = payload.get("cliente").toString();

        Venda venda = new Venda(data, cliente);
        venda = vendaRepository.save(venda);

        List<Map<String, Object>> itens = (List<Map<String, Object>>) payload.get("itens");
        double totalVenda = 0.0;

        for (Map<String, Object> item : itens) {
            Long produtoId = Long.parseLong(item.get("produtoId").toString());
            String tipoEmbalagem = item.get("tipoEmbalagem").toString();
            int quantidade = Integer.parseInt(item.get("quantidade").toString());

            Produto produto = produtoRepository.findById(produtoId)
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

            ItemVenda itemVenda = new ItemVenda(tipoEmbalagem, quantidade, produto, venda);
            totalVenda += itemVenda.getTotalItem();

            venda.getItens().add(itemVenda); // Corrigido para getItens()
        }

        venda.setTotal(totalVenda);
        return ResponseEntity.ok(vendaRepository.save(venda));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Venda> getVendaById(@PathVariable Long id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada"));
        return ResponseEntity.ok(venda);
    }
}