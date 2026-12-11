package com.production.api.service;

import com.production.api.model.Employe;
import com.production.api.model.dto.EmployeDTO;
import com.production.api.model.mapper.EmployeMapper;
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

    public Mono<Employe> ajouterEmploye(Employe employe) {
        return Mono.fromCallable(() -> {
            log.info("Saving employe to database: {}", employe);
            Employe saved = employeRepository.save(employe);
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
            log.info("Employe modifie avec id: {}", employeExistant.getId());
            return employeExistant;
        }).subscribeOn(Schedulers.boundedElastic());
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
}

