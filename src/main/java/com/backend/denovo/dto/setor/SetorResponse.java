package com.backend.denovo.dto.setor;

import java.util.List;

import com.backend.denovo.dto.equipamento.EquipamentoResponse;

public record SetorResponse (
    long id,
    String nome,
    List<EquipamentoResponse> equipamentos
){
    
}
