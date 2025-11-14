package br.pucpr.devops.controller;

import br.pucpr.devops.model.Filme;
import br.pucpr.devops.repository.FilmeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeRepository repo;

    public FilmeController(FilmeRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Filme> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Filme> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Filme criar(@RequestBody Filme f) {
        // Garante que o ID é null para criação
        f.setId(null);
        return repo.save(f);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Filme> atualizar(@PathVariable Long id, @RequestBody Filme dto) {
        return repo.findById(id).map(f -> {
            f.setTitulo(dto.getTitulo());
            f.setAno(dto.getAno());
            f.setGenero(dto.getGenero());
            return ResponseEntity.ok(repo.save(f));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}