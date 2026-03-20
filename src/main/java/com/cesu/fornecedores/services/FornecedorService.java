package com.cesu.fornecedores.services;

import com.cesu.fornecedores.models.Fornecedor;
import com.cesu.fornecedores.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository fr;

    public Optional<Fornecedor> get(Long id) {
        return fr.findById(id);
    }

    public List<Fornecedor> getAll() {
        return fr.findAll();
    }

    public Fornecedor create(Fornecedor f) {
        return fr.save(f);
    }

    public void delete(Long id) {
        fr.deleteById(id);
    }
}
