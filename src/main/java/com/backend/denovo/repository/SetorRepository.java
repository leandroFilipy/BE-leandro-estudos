package com.backend.denovo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.backend.denovo.model.Setor;

@Repository
public interface SetorRepository extends JpaRepository<Setor, Long>{
    
}
