package com.production.api.model.mapper;
import com.production.api.model.Departement;
import com.production.api.model.DepartementEmploye;
import com.production.api.model.Employe;
import com.production.api.model.dto.DepartementsEmpployesDTO;
import com.production.api.util.Status;
import org.mapstruct.Mapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
/**
 * Construit, pour chaque departement : libelle, description, responsable (prenom nom),
 * nombre total d'employes et nombre d'employes actifs.
 */
@Mapper(componentModel = "spring")
public interface DepartementsEmpployesMapper {
    default List<DepartementsEmpployesDTO> toDtoList(List<Departement> departements,
                                                     List<DepartementEmploye> liens,
                                                     List<Employe> employes) {
        if (departements == null) {
            return new ArrayList<>();
        }
        List<DepartementEmploye> liensSafe = liens == null ? List.of() : liens;
        List<Employe> employesSafe = employes == null ? List.of() : employes;
        return departements.stream()
                .map(departement -> toDto(departement, liensSafe, employesSafe))
                .toList();
    }
    default DepartementsEmpployesDTO toDto(Departement departement,
                                           List<DepartementEmploye> liens,
                                           List<Employe> employes) {
        if (departement == null) {
            return null;
        }
        // Liens de ce departement uniquement
        List<DepartementEmploye> liensDuDepartement = liens.stream()
                .filter(l -> l.getDepartement() != null && Objects.equals(l.getDepartement().getId(), departement.getId()))
                .toList();
        // Employes du departement : rattaches directement (employe.departement) ou via DepartementEmploye (sans doublon)
        Map<Long, Employe> employesDuDepartement = Stream.concat(
                        employes.stream()
                                .filter(e -> e.getDepartement() != null
                                        && Objects.equals(e.getDepartement().getId(), departement.getId())),
                        liensDuDepartement.stream().map(DepartementEmploye::getEmploye))
                .filter(e -> e != null && e.getId() != null)
                .collect(Collectors.toMap(Employe::getId, e -> e, (a, b) -> a, LinkedHashMap::new));
        Employe responsable = liensDuDepartement.stream()
                .filter(l -> Boolean.TRUE.equals(l.getResponsable()))
                .map(DepartementEmploye::getEmploye)
                .filter(Objects::nonNull)
                .findFirst()
                .orElse(null);
        long nbrEnConge = employesDuDepartement.values().stream()
                .filter(e -> e.getStatus() != null && Status.En_CONGE.getValue().equalsIgnoreCase(e.getStatus().trim()))
                .count();
        long nbrEnTeleTravail = employesDuDepartement.values().stream()
                .filter(e -> e.getStatus() != null && Status.TELE_TRAVAIL.getValue().equalsIgnoreCase(e.getStatus().trim()))
                .count();
        long nbrActifs = employesDuDepartement.values().stream()
                .filter(e -> e.getStatus() != null && Status.ACTIF.getValue().equalsIgnoreCase(e.getStatus().trim()))
                .count();
        DepartementsEmpployesDTO dto = new DepartementsEmpployesDTO();
        dto.setEmployes(new ArrayList<>(employesDuDepartement.values()));
        dto.setLibelle(departement.getLibelle());
        dto.setDescription(departement.getDescription());
        dto.setResponsable(responsable == null ? null : nomComplet(responsable));
        dto.setNbrEmployes(String.valueOf(employesDuDepartement.size()));
        dto.setNbrActifs(String.valueOf(nbrActifs));
        dto.setNbrEnConge(String.valueOf(nbrEnConge));
        dto.setNbrEnTeleTravail(String.valueOf(nbrEnTeleTravail));
        return dto;
    }
    /** Compare le status (texte) de l'employe a un nom d'enum Status, sans tenir compte de la casse. */
    default boolean aStatus(Employe employe, String statusAttendu) {
        return employe.getStatus() != null && statusAttendu.equalsIgnoreCase(employe.getStatus().trim());
    }
    default String nomComplet(Employe employe) {
        String result = Stream.of(employe.getPrenom(), employe.getNom())
                .filter(s -> s != null && !s.isBlank())
                .map(String::trim)
                .collect(Collectors.joining(" "));
        return result.isEmpty() ? null : result;
    }
}
