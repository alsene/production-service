package com.production.api.service;

import com.production.api.model.Etude;
import com.production.api.model.dto.EtudeDTO;
import com.production.api.model.mapper.EtudeMapper;
import com.production.api.repository.EtudeRepository;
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
public class SrvEtude {
    private final EtudeRepository etudeRepository;
    private final EtudeMapper etudeMapper;

    public Mono<Etude> ajouterEtude(Etude etude) {
        return Mono.fromCallable(() -> {
            log.info("Saving etude to database: {}", etude);
            Etude saved = etudeRepository.save(etude);
            log.info("Etude saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<Etude> modifierEtude(EtudeDTO etudeDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying etude: {}", etudeDTO);

            if (etudeDTO.getId() == null) {
                throw new IllegalArgumentException("L'id de l'etude est requis pour la modification");
            }

            Etude etudeExistante = etudeRepository.findById(etudeDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Etude not found with id: " + etudeDTO.getId()));

            etudeMapper.updateObjFromDto(etudeDTO, etudeExistante);
            etudeExistante.setDateModification(new Date());

            etudeRepository.save(etudeExistante);
            log.info("Etude modifiee avec id: {}", etudeExistante.getId());
            return etudeExistante;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerEtude(Long id) {
        return Mono.fromCallable(() -> {
            Etude existingEtude = getEtudeById(id).block();
            if (existingEtude == null) {
                log.warn("Etude not found with id: {}", id);
                return null;
            }

            etudeRepository.deleteById(existingEtude.getId());
            log.info("Etude deleted with id: {}", existingEtude.getId());
            return null;
        });
    }

    public Mono<Etude> getEtudeById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching etude with id: {}", id);
            return etudeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Etude not found with id: " + id));
        });
    }

    public Mono<List<Etude>> getAllEtudesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all etudes from database");
            return etudeRepository.findAll();
        });
    }
}

