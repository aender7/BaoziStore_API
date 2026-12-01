package br.com.baozi.store.controller;
import br.com.baozi.store.model.*; import br.com.baozi.store.repository.*; import br.com.baozi.store.exception.*; import jakarta.validation.*; import jakarta.validation.constraints.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.math.*; import java.util.*;
@RestController @RequestMapping("/api/produtos") public class ProdutoController{
 private final ProdutoRepository repo; public ProdutoController(ProdutoRepository r){repo=r;}
 public record Req(@NotBlank String nome,@NotNull @DecimalMin("0.01") BigDecimal preco,@NotNull Boolean estoque){}
 @PostMapping public ResponseEntity<Produto> criar(@Valid @RequestBody Req r){return ResponseEntity.status(201).body(repo.save(new Produto(r.nome(),r.preco(),r.estoque())));}
 @GetMapping public List<Produto> listar(){return repo.findAll();}
 @GetMapping("/{id}") public Produto buscar(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Produto não encontrado: "+id));}
 @PutMapping("/{id}") public Produto atualizar(@PathVariable Long id,@Valid @RequestBody Req r){Produto p=buscar(id);p.setNome(r.nome());p.setPreco(r.preco());p.setEstoque(r.estoque());return repo.save(p);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){repo.delete(buscar(id));return ResponseEntity.noContent().build();}
}