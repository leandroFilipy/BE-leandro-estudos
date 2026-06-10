package com.backend.denovo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.backend.denovo.model.Equipamento;
import com.backend.denovo.projection.RelatorioProjection;

@Repository
public interface EquipamentoRepository extends JpaRepository<Equipamento, Long>{
    
    @Query(value="SELECT e.nome AS nomeEquipamento, e.valor AS valorEquipamento, s.nome AS nomeSetor FROM equipamento e JOIN Setor s ON e.setor_id = s.id", nativeQuery=true)
    List<RelatorioProjection> relatorio();

    @Query("SELECT e FROM Equipamento e WHERE e.setor.id = :id")
    List<Equipamento> equipamentosPorSetor(@Param("id") long id);
}
