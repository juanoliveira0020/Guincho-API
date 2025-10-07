package com.example.guincho;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/solicitacoes")
@CrossOrigin
public class GuinchoController {

    private final GuinchoRepository repository;

    public GuinchoController(GuinchoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Guincho> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Guincho> get(@PathVariable Long id) {
        return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Guincho> create(@Valid @RequestBody GuinchoRequest req) {
        Guincho entity = Guincho.builder()
                .placaVeiculo(req.placaVeiculo())
                .nomeCliente(req.nomeCliente())
                .foneCelular(req.foneCelular())
                .endereco(req.endereco())
                .cidade(req.cidade())
                .build();
        Guincho saved = repository.save(entity);
        return ResponseEntity.created(URI.create("/api/solicitacoes/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guincho> update(@PathVariable Long id, @Valid @RequestBody GuinchoRequest req) {
        return repository.findById(id).map(existing -> {
            existing.setPlacaVeiculo(req.placaVeiculo());
            existing.setNomeCliente(req.nomeCliente());
            existing.setFoneCelular(req.foneCelular());
            existing.setEndereco(req.endereco());
            existing.setCidade(req.cidade());
            return ResponseEntity.ok(repository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repository.findById(id).map(e -> {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
