package com.production.api.service;
import com.production.api.model.DepartementEmploye;
import com.production.api.model.dto.DepartementEmployeDTO;
import com.production.api.model.mapper.DepartementEmployeMapper;
import com.production.api.repository.DepartementEmployeRepository;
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
public class SrvDepartementEmploye {
    private final DepartementEmployeRepository departementEmployeRepository;
    private final DepartementEmployeMapper departementEmployeMapper;

    public Mono<DepartementEmploye> ajouterDepartementEmploye(DepartementEmploye departementEmploye) {
        return Mono.fromCallable(() -> {
            log.info("Saving DepartementEmploye to database: {}", departementEmploye);
            DepartementEmploye saved = departementEmployeRepository.save(departementEmploye);
            log.info("DepartementEmploye saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<DepartementEmploye> modifierDepartementEmploye(DepartementEmployeDTO departementEmployeDTO) {
        return Mono.fromCallable(() -> {

            log.info("Modifying DepartementEmploye: {}", departementEmployeDTO);
            if (departementEmployeDTO.getId() == null) {
                throw new IllegalArgumentException("L'id du DepartementEmploye est requis pour la modification");
            }

            DepartementEmploye existant = departementEmployeRepository.findById(departementEmployeDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("DepartementEmploye not found with id: " + departementEmployeDTO.getId()));

            departementEmployeMapper.updateObjFromDto(departementEmployeDTO, existant);

            existant.setDateModification(new Date());
            departementEmployeRepository.save(existant);

            log.info("DepartementEmploye modifie avec id: {}", existant.getId());
            return existant;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerDepartementEmploye(Long id) {
        return Mono.fromCallable(() -> {
            DepartementEmploye existant = getDepartementEmployeById(id).block();
            if (existant == null) {
                log.warn("DepartementEmploye not found with id: {}", id);
                return null;
            }
            departementEmployeRepository.deleteById(existant.getId());
            log.info("DepartementEmploye deleted with id: {}", existant.getId());
            return null;
        });
    }

    public Mono<DepartementEmploye> getDepartementEmployeById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching DepartementEmploye with id: {}", id);
            return departementEmployeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("DepartementEmploye not found with id: " + id));
        });
    }

    public Mono<List<DepartementEmploye>> getAllDepartementEmployesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all DepartementEmployes from database");
            return departementEmployeRepository.findAll();
        });
    }

    public Mono<List<DepartementEmploye>> getDepartementEmployesByEmployeId(Long employeId) {
        return Mono.fromCallable(() -> {
            log.info("Fetching DepartementEmployes for employe id: {}", employeId);
            return departementEmployeRepository.findByEmployeId(employeId);
        });
    }

    public Mono<List<DepartementEmploye>> getDepartementEmployesByDepartementId(Long departementId) {
        return Mono.fromCallable(() -> {
            log.info("Fetching DepartementEmployes for departement id: {}", departementId);
            return departementEmployeRepository.findByDepartementId(departementId);
        });
    }
}
