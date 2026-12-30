package com.production.api.service;

import com.production.api.model.DemandeConge;
import com.production.api.model.Employe;
import com.production.api.model.dto.DemandeCongeDTO;
import com.production.api.model.mapper.DemandeCongeMapper;
import com.production.api.repository.DemandeCongeRepository;
import com.production.api.repository.EmployeRepository;
import com.production.api.util.StatutConge;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Service
@Slf4j
@RequiredArgsConstructor
public class SrvDemandeConge {
    private final DemandeCongeRepository demandeCongeRepository;
    private final EmployeRepository employeRepository;
    private final DemandeCongeMapper demandeCongeMapper;

    public Mono<DemandeConge> ajouterConge(DemandeConge demandeConge) {
        return Mono.fromCallable(() -> {
            log.info("Saving conge to database: {}", demandeConge);
            DemandeConge saved = demandeCongeRepository.save(demandeConge);
            log.info("Conge saved with id: {}", saved.getId());
            return saved;
        });
    }

    public DemandeConge soumettreDemande(Long employeId, DemandeConge demande) {
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new RuntimeException("Employé introuvable"));

        if (demande.getDateFin().isBefore(demande.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit être postérieure à la date de début");
        }

        long joursDemandes = ChronoUnit.DAYS.between(demande.getDateDebut(), demande.getDateFin()) + 1;
        if (Integer.parseInt(employe.getSoldeConges()) < joursDemandes) {
            throw new IllegalStateException("Solde de congés insuffisant");
        }

        demande.setEmploye(employe);
        demande.setStatus(StatutConge.EN_ATTENTE);
        return demandeCongeRepository.save(demande);
    }
    @Transactional
    public DemandeConge traiterDemande(Long demandeId, StatutConge nouveauStatut) {
        DemandeConge demande = demandeCongeRepository.findById(demandeId)
                .orElseThrow(() -> new RuntimeException("Demande introuvable"));

        if (demande.getStatus() != StatutConge.EN_ATTENTE) {
            throw new IllegalStateException("Cette demande a déjà été traitée");
        }

        if (nouveauStatut == StatutConge.APPROUVE) {
            Employe employe = demande.getEmploye();
            int jours = (int) ChronoUnit.DAYS.between(demande.getDateDebut(), demande.getDateFin()) + 1;

            if (Integer.parseInt(employe.getSoldeConges()) < jours) {
                throw new IllegalStateException("Solde insuffisant au moment de la validation");
            }
            employe.setSoldeConges(String.valueOf(Integer.parseInt(employe.getSoldeConges())- jours));
            employeRepository.save(employe);
        }

        demande.setStatus(nouveauStatut);
        return demandeCongeRepository.save(demande);
    }

    public List<DemandeConge> listerParEmploye(Long employeId) {
        return demandeCongeRepository.findByEmployeId(employeId);
    }

    @Transactional
    public Mono<DemandeConge> modifierConge(DemandeCongeDTO demandeCongeDTO) {
        return Mono.fromCallable(() -> {
            log.info("Modifying conge: {}", demandeCongeDTO);

            if (demandeCongeDTO.getId() == null) {
                throw new IllegalArgumentException("L'id du conge est requis pour la modification");
            }

            DemandeConge demandeCongeExistant = demandeCongeRepository.findById(demandeCongeDTO.getId())
                    .orElseThrow(() -> new IllegalArgumentException("Conge not found with id: " + demandeCongeDTO.getId()));

            demandeCongeMapper.updateObjFromDto(demandeCongeDTO, demandeCongeExistant);
            demandeCongeExistant.setDateModification(new Date());

            demandeCongeRepository.save(demandeCongeExistant);
            log.info("Conge modifie avec id: {}", demandeCongeExistant.getId());
            return demandeCongeExistant;
        }).subscribeOn(Schedulers.boundedElastic());
    }

    /**
     * Calcule le nombre de jours ouvrés entre deux dates incluses.
     *
     * @param dateDebut    Date de début du congé
     * @param dateFin      Date de fin du congé
     * @param demiJournee  Optionnel : retirer 0.5 jour (ex: début après-midi ou fin matin)
     * @param joursFeries  Liste des jours fériés (chargés depuis la BDD)
     * @return Nombre de jours décomptés
     */
    public double calculerJoursOuvres(LocalDate dateDebut, LocalDate dateFin, Set<LocalDate> joursFeries, boolean demiJournee) {

        if (dateDebut == null || dateFin == null || dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("La date de fin doit être postérieure ou égale à la date de début.");
        }

        long joursOuvres = dateDebut.datesUntil(dateFin.plusDays(1))
                .filter(date -> !estWeekend(date))
                .filter(date -> !joursFeries.contains(date))
                .count();

        double total = (double) joursOuvres;

        if (demiJournee && total > 0) {
            total -= 0.5;
        }

        return total;
    }

    private boolean estWeekend(LocalDate date) {
        DayOfWeek jour = date.getDayOfWeek();
        return jour == DayOfWeek.SATURDAY || jour == DayOfWeek.SUNDAY;
    }

    public Mono<Void> supprimerConge(Long id) {
        return Mono.fromCallable(() -> {
            DemandeConge existingDemandeConge = getCongeById(id).block();
            if (existingDemandeConge == null) {
                log.warn("Conge not found with id: {}", id);
                return null;
            }

            demandeCongeRepository.deleteById(existingDemandeConge.getId());
            log.info("Conge deleted with id: {}", existingDemandeConge.getId());
            return null;
        });
    }

    public Mono<DemandeConge> getCongeById(Long id) {
        return Mono.fromCallable(() -> {
            log.info("Fetching conge with id: {}", id);
            return demandeCongeRepository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Conge not found with id: " + id));
        });
    }

    public Mono<List<DemandeConge>> getAllCongesFromDB() {
        return Mono.fromCallable(() -> {
            log.info("Fetching all conges from database");
            return demandeCongeRepository.findAll();
        });
    }
}

