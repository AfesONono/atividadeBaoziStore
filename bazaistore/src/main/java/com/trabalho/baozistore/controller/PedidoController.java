package com.trabalho.baozistore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // importa tudo (GET, POST, etc)

import com.trabalho.baozistore.model.Pedido;
import com.trabalho.baozistore.repository.PedidoRepository;

import java.util.List;



@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    // GET - listar todos
    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }

    // GET - buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(pedido -> ResponseEntity.ok(pedido))
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - criar pedido
    @PostMapping
    public Pedido create(@RequestBody Pedido pedido) {
        return repository.save(pedido);

    }

    // DELETE - deletar pedido por id
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        return repository.findById(id).map(pedido -> {
            repository.deleteById(id);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}