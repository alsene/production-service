package com.production.api.service;

import com.production.api.model.Diplome;
import com.production.api.model.dto.DiplomeDTO;
import com.production.api.model.mapper.DiplomeMapper;
import com.production.api.repository.DiplomeRepository;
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
public class SrvDiplome {
    private final DiplomeRepository diplomeRepository;
    private final DiplomeMapper diplomeMapper;

    public Mono<Diplome> ajouterDiplome(Diplome diplome) {
        return Mono.fromCallable(() -> {
            log.info("Saving diplome to database: {}", diplome);
            Diplome saved = diplomeRepository.save(diplome);
            log.info("Diplome saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<Diplome> modifierDiplome(DiplomeDTO diplomeDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying diplome: {}", diplomeDTO);

            if (diplomeDTO.getId() == null) {
                throw new IllegalArgumentException("L'id du diplome est requis pour la modification");
            }

            Diplome diplomeExistant = diplomeRepository.findById(diplomeDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Diplome not found with id: " + diplomeDTO.getId()));

            diplomeMapper.updateObjFromDto(diplomeDTO, diplomeExistant);
            diplomeExistant.setDateModification(new Date());

            diplomeRepository.save(diplomeExistant);
            log.info("Diplome modifie avec id: {}", diplomeExistant.getId());
            return diplomeExistant;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerDiplome(Long id) {
        return Mono.fromCallable(() -> {
            Diplome existingDiplome = getDiplomeById(id).block();
            if (existingDiplome == null) {
                log.warn("Diplome not found with id: {}", id);
                return null;
            }

            diplomeRepository.deleteById(existingDiplome.getId());
            log.info("Diplome deleted with id: {}", existingDiplome.getId());
            return null;
        });
    }

    public Mono<Diplome> getDiplomeById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching diplome with id: {}", id);
            return diplomeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Diplome not found with id: " + id));
        });
    }

    public Mono<List<Diplome>> getAllDiplomesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all diplomes from database");
            return diplomeRepository.findAll();
        });
    }
}

