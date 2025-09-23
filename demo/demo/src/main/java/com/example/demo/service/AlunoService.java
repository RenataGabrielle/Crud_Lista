package com.example.demo.service;

import com.example.demo.model.Aluno;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {
    private List<Aluno> alunos = new ArrayList<>();
    private Long idCounter = 1L;

    // Listar todos
    public List<Aluno> listarTodos() {
        return alunos;
    }

    // Buscar por ID
    public Optional<Aluno> buscarPorId(Long id) {
        return alunos.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    // Adicionar aluno
    public Aluno adicionar(Aluno aluno) {
        aluno.setId(idCounter++);
        alunos.add(aluno);
        return aluno;
    }

    // Atualizar aluno
    public Optional<Aluno> atualizar(Long id, Aluno alunoAtualizado) {
        Optional<Aluno> alunoExistente = buscarPorId(id);
        alunoExistente.ifPresent(a -> {
            a.setNome(alunoAtualizado.getNome());
            a.setCurso(alunoAtualizado.getCurso());
        });
        return alunoExistente;
    }

    // Remover aluno
    public boolean remover(Long id) {
        return alunos.removeIf(a -> a.getId().equals(id));
    }
}
