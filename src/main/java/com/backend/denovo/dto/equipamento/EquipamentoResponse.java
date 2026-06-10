package com.backend.denovo.dto.equipamento;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.backend.denovo.dto.setor.SetorResume;

public record EquipamentoResponse (
    Long id,
    String nome,
    String numeroDeSerie,
    BigDecimal valor,
    LocalDate dataAquisicao,
    SetorResume setor
){
    
}
