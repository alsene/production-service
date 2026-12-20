package com.production.api.repository;

import com.production.api.model.Departement;
import com.production.api.model.DepartementEmploye;
import com.production.api.model.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface DepartementEmployeRepository extends JpaRepository<DepartementEmploye, Long> {

    Optional<DepartementEmploye> findByDepartementAndEmploye(Departement departement, Employe employe);

    List<DepartementEmploye> findByDepartementAndResponsableTrue(Departement departement);

    @Query("SELECT depemp FROM DepartementEmploye depemp WHERE depemp.employe.id = :employeId")
    List<DepartementEmploye> findByEmployeId(Long employeId);

    @Query("SELECT depemp FROM DepartementEmploye depemp WHERE depemp.departement.id = :departementId")
    List<DepartementEmploye> findByDepartementId(Long departementId);
}
