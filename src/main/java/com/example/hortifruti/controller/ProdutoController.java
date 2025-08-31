package com.example.hortifruti.controller;

import com.example.hortifruti.model.Produto;
import com.example.hortifruti.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:8080")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    // Endpoint original para o frontend (formato específico)
    @GetMapping("/produtos")
    public Map<String, Map<String, Object>> getAllProdutos() {
        List<Produto> produtos = produtoRepository.findAll();

        return produtos.stream().collect(Collectors.toMap(
                Produto::getNome,
                produto -> {
                    Map<String, Object> detalhes = new HashMap<>();
                    detalhes.put("valor200m", produto.getValor200m());
                    detalhes.put("valor15m", produto.getValor15m());
                    detalhes.put("mudas200m", produto.getMudasPorCaixa200m());
                    detalhes.put("mudas15m", produto.getMudasPorCaixa15m());
                    return detalhes;
                }
        ));
    }

    // Novo endpoint - versão simplificada para seleção de produtos
    @GetMapping("/produtos/simplificado")
    public List<Map<String, Object>> getProdutosSimplificado() {
        return produtoRepository.findAll().stream()
                .map(p -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", p.getId());
                    map.put("nome", p.getNome());
                    map.put("valor200m", p.getValor200m());
                    map.put("valor15m", p.getValor15m());
                    return map;
                })
                .collect(Collectors.toList());
    }

    // Endpoint para adicionar um novo produto
    @PostMapping("/produtos")
    public Produto createProduto(@RequestBody Produto produto) {
        return produtoRepository.save(produto);
    }

    // Endpoint para buscar um produto por ID
    @GetMapping("/produtos/{id}")
    public ResponseEntity<Produto> getProdutoById(@PathVariable Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));
        return ResponseEntity.ok(produto);
    }

    // Endpoint para atualizar um produto
    @PutMapping("/produtos/{id}")
    public ResponseEntity<Produto> updateProduto(@PathVariable Long id, @RequestBody Produto produtoDetails) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado com id: " + id));

        produto.setNome(produtoDetails.getNome());
        produto.setValor200m(produtoDetails.getValor200m());
        produto.setValor15m(produtoDetails.getValor15m());

        Produto updatedProduto = produtoRepository.save(produto);
        return ResponseEntity.ok(updatedProduto);
    }

    // Endpoint para deletar um produto
    @DeleteMapping("/produtos/{id}")
    public ResponseEntity<?> deleteProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}