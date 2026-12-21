package com.production.api.repository;
import com.production.api.model.Employe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface EmployeRepository extends JpaRepository<Employe, Long> {
    @Query("SELECT emp FROM Employe emp WHERE emp.manager = :manager")
    List<Employe> findByManager(Boolean manager);

    @Query("SELECT emp FROM Employe emp WHERE emp.status IS NULL OR UPPER(emp.status) <> 'INACTIF'")
    List<Employe> findAllEmployes();
}
