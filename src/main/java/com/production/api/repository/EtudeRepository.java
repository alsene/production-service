package com.production.api.repository;

import com.production.api.model.Etude;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudeRepository extends JpaRepository<Etude, Long> {
}

