package com.backend.denovo.mapper;

import org.springframework.stereotype.Component;

import com.backend.denovo.dto.setor.SetorRequest;
import com.backend.denovo.dto.setor.SetorResponse;
import com.backend.denovo.model.Setor;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SetorMapper {
    
    private final EquipamentoMapper mapper;

    public Setor toEntity(SetorRequest setor){
        return new Setor(
            setor.nome()
        );
    }

    public SetorResponse toResponse(Setor setor){
        return new SetorResponse(
            setor.getId(),
            setor.getNome(),
            setor.getEquipamentos() != null? setor.getEquipamentos().stream().map(mapper::toResponse).toList(): null
        );
    }
}
