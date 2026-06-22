package br.edu.ifsc.fln.oficina.ofuscadosboxerweb.controller;

import br.edu.ifsc.fln.oficina.domain.Servico;
import br.edu.ifsc.fln.oficina.repository.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/servicos")
public class ServicoController
{
    @Autowired
    private ServicoRepository repository;

    @GetMapping
    public List<Servico> listarTodos()
    {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Servico> buscarPorId(@PathVariable Integer id)
    {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Servico> criar(@RequestBody Servico servico)
    {
        Servico salvo = repository.save(servico);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Servico> atualizar(@PathVariable Integer id, @RequestBody Servico servico)
    {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        servico.setId(id);
        Servico atualizado = repository.save(servico);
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

