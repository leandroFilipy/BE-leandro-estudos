package com.backend.denovo.mapper;

import org.springframework.stereotype.Component;

import com.backend.denovo.dto.equipamento.EquipamentoRequest;
import com.backend.denovo.dto.equipamento.EquipamentoResponse;
import com.backend.denovo.dto.setor.SetorResume;
import com.backend.denovo.model.Equipamento;

@Component
public class EquipamentoMapper {
    

    public Equipamento toEntity(EquipamentoRequest equipamentoRequest){
        return new Equipamento(
            equipamentoRequest.nome(),
            equipamentoRequest.numeroDeSerie(),
            equipamentoRequest.valor(),
            equipamentoRequest.dataAquisicao()
        );
    }

    public EquipamentoResponse toResponse(Equipamento equipamento){
        return new EquipamentoResponse(
            equipamento.getId(),
            equipamento.getNome(),
            equipamento.getNumeroDeSerie(),
            equipamento.getValor(),
            equipamento.getDataAquisicao(),
            new SetorResume(
                equipamento.getSetor().getId(),
                equipamento.getSetor().getNome()
            )
        );
    }
}
