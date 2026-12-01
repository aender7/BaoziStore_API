package br.com.baozi.store.model;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="clientes") public class Cliente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=120) private String nome;
 @Column(nullable=false) private LocalDate clienteDesde;
 public Cliente(){} public Cliente(String n,LocalDate d){nome=n;clienteDesde=d;}
 public Long getId(){return id;} public String getNome(){return nome;} public void setNome(String v){nome=v;}
 public LocalDate getClienteDesde(){return clienteDesde;} public void setClienteDesde(LocalDate v){clienteDesde=v;}
}