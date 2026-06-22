package br.edu.ifsc.fln.oficina.ofuscadosboxerweb.controller;

import br.edu.ifsc.fln.oficina.domain.Fornecedores;
import br.edu.ifsc.fln.oficina.repository.FornecedoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/fornecedores")
public class FornecedoresController
{
    @Autowired
    private FornecedoresRepository repository;

    @GetMapping
    public List<Fornecedores> listarTodos()
    {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fornecedores> buscarPorId(@PathVariable Integer id)
    {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Fornecedores> criar(@RequestBody Fornecedores fornecedor)
    {
        Fornecedores salvo = repository.save(fornecedor);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fornecedores> atualizar(@PathVariable Integer id, @RequestBody Fornecedores fornecedor)
    {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        fornecedor.setId(id);
        Fornecedores atualizado = repository.save(fornecedor);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Integer id)
    {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

