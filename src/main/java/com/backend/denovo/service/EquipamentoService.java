package com.backend.denovo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.backend.denovo.dto.equipamento.EquipamentoRequest;
import com.backend.denovo.dto.equipamento.EquipamentoResponse;
import com.backend.denovo.mapper.EquipamentoMapper;
import com.backend.denovo.model.Equipamento;
import com.backend.denovo.model.Setor;
import com.backend.denovo.projection.RelatorioProjection;
import com.backend.denovo.repository.EquipamentoRepository;
import com.backend.denovo.repository.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EquipamentoService {
    
    private final EquipamentoMapper mapper;
    private final EquipamentoRepository repository;
    private final SetorRepository setorRepository;


    public EquipamentoResponse create(EquipamentoRequest equipamentoRequest){
        Setor setor = setorRepository.findById(equipamentoRequest.idSetor()).orElseThrow(()-> new RuntimeException());
        Equipamento equipamento = mapper.toEntity(equipamentoRequest);
        equipamento.setSetor(setor);
        Equipamento equipamentoSalvo = repository.save(equipamento);
        EquipamentoResponse equipamentoResponse = mapper.toResponse(equipamentoSalvo);
        return equipamentoResponse;
    }

    public EquipamentoResponse findById(long id){
        Equipamento equipamento = repository.findById(id).orElseThrow(()-> new RuntimeException());
        EquipamentoResponse equipamentoResponse = mapper.toResponse(equipamento);
        return equipamentoResponse;
    }

    public List<EquipamentoResponse> listAll(){
        List<Equipamento> equipamentos = repository.findAll();
        List<EquipamentoResponse> dto = new ArrayList<>();

        for(Equipamento e: equipamentos){
            dto.add(mapper.toResponse(e));
        }
        return dto;
    }

    public EquipamentoResponse update(long id, EquipamentoRequest equipamentoRequest){
        Setor setor = setorRepository.findById(equipamentoRequest.idSetor()).orElseThrow(()-> new RuntimeException());
        Equipamento equipamento = mapper.toEntity(equipamentoRequest);
        equipamento.setId(id);
        equipamento.setNome(equipamentoRequest.nome());
        equipamento.setNumeroDeSerie(equipamentoRequest.numeroDeSerie());
        equipamento.setValor(equipamentoRequest.valor());
        equipamento.setDataAquisicao(equipamentoRequest.dataAquisicao());
        equipamento.setSetor(setor);
        Equipamento equipamentoSalvo = repository.save(equipamento);
        EquipamentoResponse equipamentoResponse = mapper.toResponse(equipamentoSalvo);
        return equipamentoResponse;
    }

    public void delete(long id){
        repository.deleteById(id);
    }

    public List<RelatorioProjection> relatorio(){
        return repository.relatorio();
    }

    public List<EquipamentoResponse> equipamentoPorSetor(long id){
        List<Equipamento> equipamentos = repository.findAll();
        List<EquipamentoResponse> dto = new ArrayList<>();

        for(Equipamento e: equipamentos){
            if(e.getSetor().getId() == id){
                dto.add(mapper.toResponse(e));
            }
        }
        return dto;
    }

}
