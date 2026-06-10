package com.backend.denovo.dto.equipamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EquipamentoRequest (
    String nome,
    String numeroDeSerie,
    BigDecimal valor,
    LocalDate dataAquisicao,
    Long idSetor
){
    
}
