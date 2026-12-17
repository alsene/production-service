package com.production.api.repository;

import com.production.api.model.DemandeConge;
import com.production.api.util.StatutConge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandeCongeRepository extends JpaRepository<DemandeConge, Long> {
    List<DemandeConge> findByEmployeId(Long employeId);
    List<DemandeConge> findByStatus(StatutConge status);
}

