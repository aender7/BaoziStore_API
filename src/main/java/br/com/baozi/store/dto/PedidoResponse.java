package br.com.baozi.store.dto;
public record PedidoResponse(Long id,Long clienteId,String clienteNome,Long produtoId,String produtoNome,Integer quantidade){}