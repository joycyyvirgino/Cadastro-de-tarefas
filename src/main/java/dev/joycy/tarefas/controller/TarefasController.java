package dev.joycy.tarefas.controller;

import dev.joycy.tarefas.model.Tarefas;
import dev.joycy.tarefas.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefasController {


    private final TarefaService tarefaService;

    public TarefasController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PutMapping("{id}")
    public Tarefas atualizarTarefas(@PathVariable Long id, @RequestBody Tarefas novaTarefa){
        return tarefaService.atualizarTarefa(id, novaTarefa);
    }

    @PostMapping
    public Tarefas criartarefa(@RequestBody Tarefas criarTarefas){
        return tarefaService.criarTarefa(criarTarefas);
    }

    @GetMapping
    public List<Tarefas> listarTarefas(){
        return tarefaService.listarTarefas();
    }

    @GetMapping("/{id}")
    public ResponseEntity <Tarefas>buscarTarefa(@PathVariable Long id){
        Tarefas tarefas = tarefaService.buscarPorId(id);
        return ResponseEntity.ok(tarefas);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void>deletartarefa(@PathVariable Long id){
        tarefaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
