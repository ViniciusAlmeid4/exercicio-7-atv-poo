package com.cesu.fornecedores.controllers;

import com.cesu.fornecedores.models.Fornecedor;
import com.cesu.fornecedores.services.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {
    @Autowired
    private FornecedorService fs;

    @GetMapping("/{id}")
    public Optional<Fornecedor> get(@PathVariable Long id) {
        return fs.get(id);
    }

    @GetMapping("")
    public List<Fornecedor> getAll() {
        return fs.getAll();
    }

    @PostMapping("")
    public ResponseEntity<Fornecedor> create(@RequestBody Fornecedor f) {
        Fornecedor created = fs.create(f);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(uri).body(f);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fs.delete(id);
        return ResponseEntity.noContent().build();
    }
}
