package com.projetoTarefaRHSpringBoot.controller;

import com.projetoTarefaRHSpringBoot.model.Funcionario;
import com.projetoTarefaRHSpringBoot.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    @Autowired
    private FuncionarioRepository repository;

    @PostMapping
    public Funcionario criar(@RequestBody Funcionario funcionario) {
        return repository.save(funcionario);
    }

    @GetMapping
    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Funcionario> buscarPorId(@PathVariable Long id) {
        return repository.findById(id);
    }

    @PutMapping("/{id}")
    public Funcionario atualizar(@PathVariable Long id, @RequestBody Funcionario funcionarioAtualizado) {
        return repository.findById(id).map(funcionario -> {
            funcionario.setNome(funcionarioAtualizado.getNome());
            funcionario.setEmail(funcionarioAtualizado.getEmail());
            funcionario.setData_contratacao(funcionarioAtualizado.getData_contratacao());
            funcionario.setSalario(funcionarioAtualizado.getSalario());
            return repository.save(funcionario);
        }).orElseGet(() -> {
            funcionarioAtualizado.setId(id);
            return repository.save(funcionarioAtualizado);
        });
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
