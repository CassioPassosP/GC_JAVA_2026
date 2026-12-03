package com.topico4.controller;

import com.topico4.entity.Tarefa;
import com.topico4.service.TarefaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public Tarefa criar(Tarefa tarefa){
        Tarefa novaTarefa = tarefaService.criar(tarefa);
        return novaTarefa;
    }

    @GetMapping
    public List<Tarefa> listarTarefas(){
        return tarefaService.findAll();
    }

    @GetMapping("/{id}")
    public Tarefa encontrarPorId(@PathVariable Long id){
        return tarefaService.findById(id);
    }

    @PutMapping("/{id}/concluir")
    public Tarefa atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa){
        return tarefaService.atualizar(id,tarefa.getConcluida());
    }

    @DeleteMapping("/{id}")
    public void remover(@PathVariable Long id){
        tarefaService.remover(id);
    }
}
