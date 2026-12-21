package com.production.api.service;
import com.production.api.model.Departement;
import com.production.api.model.DepartementEmploye;
import com.production.api.model.Employe;
import com.production.api.model.dto.EmployeDTO;
import com.production.api.model.mapper.EmployeMapper;
import com.production.api.repository.DepartementEmployeRepository;
import com.production.api.repository.EmployeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;
import java.util.Date;
import java.util.List;
@Service
@Slf4j
@RequiredArgsConstructor
public class SrvEmploye {
    private final EmployeRepository employeRepository;
    private final EmployeMapper employeMapper;
    private final DepartementEmployeRepository departementEmployeRepository;
    public Mono<Employe> ajouterEmploye(Employe employe) {
        return Mono.fromCallable(() -> {
            log.info("Saving employe to database: {}", employe);
            Employe saved = employeRepository.save(employe);
            affecterResponsableDepartement(saved);
            log.info("Employe saved with id: {}", saved.getId());
            return saved;
        });
    }
    @Transactional
    public Mono<Employe> modifierEmploye(EmployeDTO employeDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying employe: {}", employeDTO);
            if (employeDTO.getId() == null) {
                throw new IllegalArgumentException("L'id de l'employe est requis pour la modification");
            }
            Employe employeExistant = employeRepository.findById(employeDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Employe not found with id: " + employeDTO.getId()));

            employeMapper.updateObjFromDto(employeDTO, employeExistant);
            employeExistant.setDateModification(new Date());

            employeRepository.save(employeExistant);

            affecterResponsableDepartement(employeExistant);

            log.info("Employe modifie avec id: {}", employeExistant.getId());
            return employeExistant;
        }).subscribeOn(Schedulers.boundedElastic());
    }
    /**
     * Si l'employé est manager, il devient le responsable de son département
     * (ligne DepartementEmploye avec responsable = true).
     * Si le département a déjà un responsable, on sort sans rien modifier.
     */
    private void affecterResponsableDepartement(Employe employe) {
        Departement departement = employe.getDepartement();
        if (!Boolean.TRUE.equals(employe.getManager()) || departement == null) {
            return;
        }

        if (!departementEmployeRepository.findByDepartementAndResponsableTrue(departement).isEmpty()) {
            log.info("Le departement {} a deja un responsable, aucune modification", departement.getId());
            return;
        }

        DepartementEmploye lien = departementEmployeRepository.findByDepartementAndEmploye(departement, employe)
                .orElseGet(() -> {
                    DepartementEmploye nouveau = new DepartementEmploye();
                    nouveau.setDepartement(departement);
                    nouveau.setEmploye(employe);
                    nouveau.setIdUserCreation(employe.getIdUserModification());
                    return nouveau;
                });

        lien.setResponsable(true);
        lien.setIdUserModification(employe.getIdUserModification());
        lien.setDateModification(new Date());
        departementEmployeRepository.save(lien);
    }
    public Mono<Void> supprimerEmploye(Long id) {
        return Mono.fromCallable(() -> {
            Employe existingEmploye = getEmployeById(id).block();
            if (existingEmploye == null) {
                log.warn("Employe not found with id: {}", id);
                return null;
            }
            employeRepository.deleteById(existingEmploye.getId());
            log.info("Employe deleted with id: {}", existingEmploye.getId());
            return null;
        });
    }
    public Mono<Employe> getEmployeById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching employe with id: {}", id);
            return employeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Employe not found with id: " + id));
        });
    }
    public Mono<List<Employe>> getAllEmployesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all employes from database");
            return employeRepository.findAll();
        });
    }
    public Mono<List<Employe>> findAllEmployes() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all employes from database sauf ceux non actifs");
            return employeRepository.findAllEmployes();
        });
    }
    public Mono<List<Employe>> getEmployesByManager(Boolean manager) {
        return Mono.fromCallable(() -> {
            log.info("Fetching employes with manager = {}", manager);
            return employeRepository.findByManager(manager);
        });
    }
}
