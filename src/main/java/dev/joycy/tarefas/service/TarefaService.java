package dev.joycy.tarefas.service;

import dev.joycy.tarefas.exeptions.RecursonaoEncontrado;
import dev.joycy.tarefas.model.Tarefas;
import dev.joycy.tarefas.repository.TarefaRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefas atualizarTarefa(Long id, Tarefas novaTarefa){
        Tarefas tarefaExistente = tarefaRepository.findById(id)
                .orElseThrow(()-> new RecursonaoEncontrado("tarefa não encontrada"));

        tarefaExistente.setTitulo(novaTarefa.getTitulo());
        tarefaExistente.setDescricao(novaTarefa.getDescricao());
        tarefaExistente.setConcluida(novaTarefa.isConcluida());
        return tarefaRepository.save(tarefaExistente);
    }
    public Tarefas criarTarefa(Tarefas t){
        return tarefaRepository.save(t);
    }



    public List<Tarefas> listarTarefas(){
        return tarefaRepository.findAll();
    }

    public Tarefas buscarPorId(Long id){
        return tarefaRepository.findById(id)
                .orElseThrow(()-> new RecursonaoEncontrado("Tarefa não encontrada!"));
    }

    public void delete(Long id){
        if(!tarefaRepository.existsById(id)){
            throw new RecursonaoEncontrado("Tarefa não encontrada!");
        }

        tarefaRepository.deleteById(id);
    }
}
