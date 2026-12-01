package br.com.baozi.store.model;
import jakarta.persistence.*;
@Entity @Table(name="pedidos") public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="cliente_id") private Cliente cliente;
 @ManyToOne(optional=false,fetch=FetchType.LAZY) @JoinColumn(name="produto_id") private Produto produto;
 @Column(nullable=false) private Integer quantidade;
 public Pedido(){} public Pedido(Cliente c,Produto p,Integer q){cliente=c;produto=p;quantidade=q;}
 public Long getId(){return id;} public Cliente getCliente(){return cliente;} public void setCliente(Cliente v){cliente=v;}
 public Produto getProduto(){return produto;} public void setProduto(Produto v){produto=v;}
 public Integer getQuantidade(){return quantidade;} public void setQuantidade(Integer v){quantidade=v;}
}