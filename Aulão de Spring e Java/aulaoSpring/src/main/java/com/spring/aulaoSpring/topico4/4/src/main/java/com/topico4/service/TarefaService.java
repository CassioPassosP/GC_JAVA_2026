package com.topico4.service;

import com.topico4.entity.Tarefa;
import com.topico4.repositoy.TarefaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    @Transactional
    public Tarefa criar(Tarefa novaTarefa) {
        return tarefaRepository.save(novaTarefa);
    }

    public List<Tarefa> findAll(){
        return tarefaRepository.findAll();
    }

    public Tarefa findById(Long id) {
        return tarefaRepository.findById(id).get();
    }

    @Transactional
    public Tarefa atualizar(Long id,Tarefa tarefaAtualizada) {
        Tarefa tarefaExistente = tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com id: " + id));

        tarefaExistente.setTitulo(tarefaAtualizada.getTitulo());
        tarefaExistente.setDescricao(tarefaAtualizada.getDescricao());
        tarefaExistente.setConcluida(tarefaAtualizada.getConcluida());
        tarefaExistente.setPrioridade(tarefaAtualizada.getPrioridade());

        return tarefaRepository.save(tarefaExistente);
    }

    public void remover(Long id) {
        tarefaRepository.deleteById(id);
    }
}
