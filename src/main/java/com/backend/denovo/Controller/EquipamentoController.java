package com.backend.denovo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.denovo.dto.equipamento.EquipamentoRequest;
import com.backend.denovo.dto.equipamento.EquipamentoResponse;
import com.backend.denovo.model.Equipamento;
import com.backend.denovo.projection.RelatorioProjection;
import com.backend.denovo.service.EquipamentoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/equipamentos")
@RequiredArgsConstructor
public class EquipamentoController {
    
    private final EquipamentoService service;


    @PostMapping
    public ResponseEntity<EquipamentoResponse> create(@RequestBody EquipamentoRequest equipamentoRequest){
        return ResponseEntity.status(201).body(service.create(equipamentoRequest));
    }

    @GetMapping
    public ResponseEntity<List<EquipamentoResponse>> listAll(){
        return ResponseEntity.status(200).body(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipamentoResponse> findById(@PathVariable long id){
        return ResponseEntity.status(200).body(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipamentoResponse> update(@PathVariable long id, @RequestBody EquipamentoRequest equipamentoRequest){
        return ResponseEntity.status(200).body(service.update(id, equipamentoRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id){
        service.delete(id);
        return ResponseEntity.status(204).build();
    }

    @GetMapping("/relatorios")
    public ResponseEntity<List<RelatorioProjection>> relatorio(){
        return ResponseEntity.status(200).body(service.relatorio());
    }

    @GetMapping("/setor/{id}")
    public ResponseEntity<List<EquipamentoResponse>> equipamentoPorSetor(@PathVariable long id){
        return ResponseEntity.status(200).body(service.equipamentoPorSetor(id));
    }


}
