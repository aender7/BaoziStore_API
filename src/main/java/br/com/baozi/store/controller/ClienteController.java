package br.com.baozi.store.controller;
import br.com.baozi.store.model.*; import br.com.baozi.store.repository.*; import br.com.baozi.store.exception.*; import jakarta.validation.*; import jakarta.validation.constraints.*; import org.springframework.http.*; import org.springframework.web.bind.annotation.*; import java.time.*; import java.util.*;
@RestController @RequestMapping("/api/clientes") public class ClienteController{
 private final ClienteRepository repo; public ClienteController(ClienteRepository r){repo=r;}
 public record Req(@NotBlank String nome,LocalDate clienteDesde){}
 @PostMapping public ResponseEntity<Cliente> criar(@Valid @RequestBody Req r){return ResponseEntity.status(201).body(repo.save(new Cliente(r.nome(),r.clienteDesde()==null?LocalDate.now():r.clienteDesde())));}
 @GetMapping public List<Cliente> listar(){return repo.findAll();}
 @GetMapping("/{id}") public Cliente buscar(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Cliente não encontrado: "+id));}
 @PutMapping("/{id}") public Cliente atualizar(@PathVariable Long id,@Valid @RequestBody Req r){Cliente c=buscar(id);c.setNome(r.nome());if(r.clienteDesde()!=null)c.setClienteDesde(r.clienteDesde());return repo.save(c);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id){repo.delete(buscar(id));return ResponseEntity.noContent().build();}
}