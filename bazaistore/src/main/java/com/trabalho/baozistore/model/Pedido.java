package com.trabalho.baozistore.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    private Long clienteId;
    private Long produtoId;
    private Integer quantidade;


    @JsonProperty("cliente")
    public void setClienteFromJson(Cliente cliente) {
        this.clienteId = cliente.getId();
    }

    @JsonProperty("produto")
    public void setProdutoFromJson(Produto produto) {
        this.produtoId = produto.getId();
    }

    
    // GETTERS e SETTERS

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}