package com.production.api.service;

import com.production.api.model.Conge;
import com.production.api.model.dto.CongeDTO;
import com.production.api.model.mapper.CongeMapper;
import com.production.api.repository.CongeRepository;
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
public class SrvConge {
    private final CongeRepository congeRepository;
    private final CongeMapper congeMapper;

    public Mono<Conge> ajouterConge(Conge conge) {
        return Mono.fromCallable(() -> {
            log.info("Saving conge to database: {}", conge);
            Conge saved = congeRepository.save(conge);
            log.info("Conge saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<Conge> modifierConge(CongeDTO congeDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying conge: {}", congeDTO);

            if (congeDTO.getId() == null) {
                throw new IllegalArgumentException("L'id du conge est requis pour la modification");
            }

            Conge congeExistant = congeRepository.findById(congeDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Conge not found with id: " + congeDTO.getId()));

            congeMapper.updateObjFromDto(congeDTO, congeExistant);
            congeExistant.setDateModification(new Date());

            congeRepository.save(congeExistant);
            log.info("Conge modifie avec id: {}", congeExistant.getId());
            return congeExistant;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerConge(Long id) {
        return Mono.fromCallable(() -> {
            Conge existingConge = getCongeById(id).block();
            if (existingConge == null) {
                log.warn("Conge not found with id: {}", id);
                return null;
            }

            congeRepository.deleteById(existingConge.getId());
            log.info("Conge deleted with id: {}", existingConge.getId());
            return null;
        });
    }

    public Mono<Conge> getCongeById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching conge with id: {}", id);
            return congeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Conge not found with id: " + id));
        });
    }

    public Mono<List<Conge>> getAllCongesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all conges from database");
            return congeRepository.findAll();
        });
    }
}

