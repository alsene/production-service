package com.production.api.service;

import com.production.api.model.Role;
import com.production.api.model.dto.RoleDTO;
import com.production.api.model.mapper.RoleMapper;
import com.production.api.repository.RoleRepository;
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
public class SrvRole {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public Mono<Role> ajouterRole(Role role) {
        return Mono.fromCallable(() -> {
            log.info("Saving role to database: {}", role);
            Role saved = roleRepository.save(role);
            log.info("Role saved with id: {}", saved.getId());
            return saved;
        });
    }

    @Transactional
    public Mono<Role> modifierRole(RoleDTO roleDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying role: {}", roleDTO);

            if (roleDTO.getId() == null) {
                throw new IllegalArgumentException("L'id du role est requis pour la modification");
            }

            Role roleExistant = roleRepository.findById(roleDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Role not found with id: " + roleDTO.getId()));

            roleMapper.updateObjFromDto(roleDTO, roleExistant);
            roleExistant.setDateModification(new Date());

            roleRepository.save(roleExistant);
            log.info("Role modifie avec id: {}", roleExistant.getId());
            return roleExistant;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    public Mono<Void> supprimerRole(Long id) {
        return Mono.fromCallable(() -> {
            Role existingRole = getRoleById(id).block();
            if (existingRole == null) {
                log.warn("Role not found with id: {}", id);
                return null;
            }

            roleRepository.deleteById(existingRole.getId());
            log.info("Role deleted with id: {}", existingRole.getId());
            return null;
        });
    }

    public Mono<Role> getRoleById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching role with id: {}", id);
            return roleRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Role not found with id: " + id));
        });
    }

    public Mono<List<Role>> getAllRolesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all roles from database");
            return roleRepository.findAll();
        });
    }
}

