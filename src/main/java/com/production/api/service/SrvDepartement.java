package com.production.api.service;

import com.production.api.model.Departement;
import com.production.api.model.dto.DepartementDTO;
import com.production.api.model.mapper.DepartementMapper;
import com.production.api.repository.DepartementRepository;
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
public class SrvDepartement {
    private final DepartementRepository departementRepository;
    private final DepartementMapper departementMapper;

    public Mono<Departement> ajouterDepartement(Departement departement) {
        return Mono.fromCallable(() -> {
            log.info("Saving Departement to database: {}", departement);
            Departement saved = departementRepository.save(departement);
            log.info("Departement saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<Departement> modifierDepartement(DepartementDTO departementDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying Departement: {}", departementDTO);

            if (departementDTO.getId() == null) {
                throw new IllegalArgumentException("L'id de la Departement est requis pour la modification");
            }

            Departement departementExistante = departementRepository.findById(departementDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Departement not found with id: " + departementDTO.getId()));

            departementMapper.updateObjFromDto(departementDTO, departementExistante);
            departementExistante.setDateModification(new Date());

            departementRepository.save(departementExistante);
            log.info("Departement modifiee avec id: {}", departementExistante.getId());
            return departementExistante;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerDepartement(Long id) {
        return Mono.fromCallable(() -> {
            Departement existingDepartement = getDepartementById(id).block();
            if (existingDepartement == null) {
                log.warn("Departement not found with id: {}", id);
                return null;
            }

            departementRepository.deleteById(existingDepartement.getId());
            log.info("Departement deleted with id: {}", existingDepartement.getId());
            return null;
        });
    }

    public Mono<Departement> getDepartementById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching Departement with id: {}", id);
            return departementRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Departement not found with id: " + id));
        });
    }

    public Mono<List<Departement>> getAllDepartementsFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all Departements from database");
            return departementRepository.findAll();
        });
    }
}

