package br.com.baozi.store.dto;
import jakarta.validation.constraints.*;
public record PedidoRequest(@NotNull Long clienteId,@NotNull Long produtoId,@NotNull @Positive Integer quantidade){}