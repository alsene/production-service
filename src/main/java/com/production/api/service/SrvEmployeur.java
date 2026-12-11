package com.production.api.service;

import com.production.api.model.Employeur;
import com.production.api.model.dto.EmployeurDTO;
import com.production.api.model.mapper.EmployeurMapper;
import com.production.api.repository.EmployeurRepository;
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
public class SrvEmployeur {
    private final EmployeurRepository employeurRepository;
    private final EmployeurMapper employeurMapper;

    public Mono<Employeur> ajouterEmployeur(Employeur employeur) {
        return Mono.fromCallable(() -> {
            log.info("Saving employeur to database: {}", employeur);
            Employeur saved = employeurRepository.save(employeur);
            log.info("Employeur saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<Employeur> modifierEmployeur(EmployeurDTO employeurDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying employeur: {}", employeurDTO);

            if (employeurDTO.getId() == null) {
                throw new IllegalArgumentException("L'id de l'employeur est requis pour la modification");
            }

            Employeur employeurExistant = employeurRepository.findById(employeurDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Employeur not found with id: " + employeurDTO.getId()));

            employeurMapper.updateObjFromDto(employeurDTO, employeurExistant);
            employeurExistant.setDateModification(new Date());

            employeurRepository.save(employeurExistant);
            log.info("Employeur modifie avec id: {}", employeurExistant.getId());
            return employeurExistant;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerEmployeur(Long id) {
        return Mono.fromCallable(() -> {
            Employeur existingEmployeur = getEmployeurById(id).block();
            if (existingEmployeur == null) {
                log.warn("Employeur not found with id: {}", id);
                return null;
            }

            employeurRepository.deleteById(existingEmployeur.getId());
            log.info("Employeur deleted with id: {}", existingEmployeur.getId());
            return null;
        });
    }

    public Mono<Employeur> getEmployeurById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching employeur with id: {}", id);
            return employeurRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Employeur not found with id: " + id));
        });
    }

    public Mono<List<Employeur>> getAllEmployeursFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all employeurs from database");
            return employeurRepository.findAll();
        });
    }
}

