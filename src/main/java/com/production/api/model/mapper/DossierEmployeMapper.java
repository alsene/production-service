package com.production.api.model.mapper;

import com.production.api.model.Diplome;
import com.production.api.model.Employeur;
import com.production.api.model.Etude;
import com.production.api.model.dto.AdresseDTO;
import com.production.api.model.dto.DiplomeDTO;
import com.production.api.model.dto.DossierEmployeDTO;
import com.production.api.model.dto.EmployeDTO;
import com.production.api.model.dto.EmployeurDTO;
import com.production.api.model.dto.EtudeDTO;
import com.production.api.model.dto.FormationDTO;
import com.production.api.model.dto.InformationDTO;
import com.production.api.model.dto.PieceDTO;
import com.production.api.model.dto.StatusDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DossierEmployeMapper {

    @Mapping(target = "id", source = "employer.id")
    @Mapping(target = "numero", source = "employer.numero")
    @Mapping(target = "nom", source = "employer.nom")
    @Mapping(target = "prenom", source = "employer.prenom")
    @Mapping(target = "email", source = "employer.email")
    @Mapping(target = "dateNaissance", source = "employer.dateNaissance")
    @Mapping(target = "dateEmbauche", source = "employer.dateEmbauche")
    @Mapping(target = "telephone", source = "employer.telephone")
    @Mapping(target = "soldeConges", source = "employer.soldeConges")
    @Mapping(target = "status", source = "employer.status")
    @Mapping(target = "typeContrat", source = "employer.typeContrat")
    @Mapping(target = "numeroRue", source = "adresse.numero")
    @Mapping(target = "rue", source = "adresse.rue")
    @Mapping(target = "ville", source = "adresse.ville")
    @Mapping(target = "province", source = "adresse.province")
    @Mapping(target = "pays", source = "adresse.pays")
    @Mapping(target = "codePostale", source = "adresse.codePostale")
    @Mapping(target = "residant", source = "information.status.residant")
    @Mapping(target = "etudiant", source = "information.status.etudiant")
    @Mapping(target = "visiteur", source = "information.status.visiteur")
    @Mapping(target = "travailleur", source = "information.status.travailleur")
    @Mapping(target = "citoyen", source = "information.status.citoyen")
    @Mapping(target = "passport", source = "information.piece.passport")
    @Mapping(target = "carteResident", source = "information.piece.carteResident")
    @Mapping(target = "permisTravail", source = "information.piece.permisTravail")
    @Mapping(target = "cv", source = "formation.cv")
    @Mapping(target = "cvData", source = "formation.cvFile")
    @Mapping(target = "etude", source = "formation.etude")
    @Mapping(target = "diplome", source = "formation.diplome")
    @Mapping(target = "employeur", source = "employeur")
    @Mapping(target = "departement", source = "employer.departement")
    @Mapping(target = "role", source = "employer.role")
    @Mapping(target = "idUserCreation", source = "employer.idUserCreation")
    @Mapping(target = "idUserModification", source = "employer.idUserModification")
    @Mapping(target = "dateCreation", source = "employer.dateCreation")
    @Mapping(target = "dateModification", source = "employer.dateModification")
    @Mapping(target = "supprimer", source = "employer.supprimer")
    @Mapping(target = "manager", source = "employer.manager")
    EmployeDTO toEmployeDTO(DossierEmployeDTO source);

    default DossierEmployeDTO toDossierEmployeDTO(EmployeDTO source) {
        if (source == null) {
            return null;
        }

        DossierEmployeDTO dossier = new DossierEmployeDTO();
        dossier.setEmployer(source);

        AdresseDTO adresse = new AdresseDTO();
        adresse.setNumero(source.getNumeroRue());
        adresse.setRue(source.getRue());
        adresse.setVille(source.getVille());
        adresse.setProvince(source.getProvince());
        adresse.setPays(source.getPays());
        adresse.setCodePostale(source.getCodePostale());
        dossier.setAdresse(adresse);

        StatusDTO status = new StatusDTO();
        status.setResidant(source.getResidant());
        status.setEtudiant(source.getEtudiant());
        status.setVisiteur(source.getVisiteur());
        status.setTravailleur(source.getTravailleur());
        status.setCitoyen(source.getCitoyen());

        PieceDTO piece = new PieceDTO();
        piece.setPassport(source.getPassport());
        piece.setCarteResident(source.getCarteResident());
        piece.setPermisTravail(source.getPermisTravail());

        InformationDTO information = new InformationDTO();
        information.setStatus(status);
        information.setPiece(piece);
        dossier.setInformation(information);

        FormationDTO formation = new FormationDTO();
        formation.setCv(source.getCv());
        formation.setCvFile(source.getCvData());
        formation.setEtude(map(source.getEtude()));
        formation.setDiplome(map(source.getDiplome()));
        dossier.setFormation(formation);

        dossier.setEmployeur(map(source.getEmployeur()));
        return dossier;
    }

    default List<DossierEmployeDTO> toDossierEmployeDTOList(List<EmployeDTO> source) {
        if (source == null) {
            return null;
        }
        return source.stream().map(this::toDossierEmployeDTO).toList();
    }

    default Etude map(EtudeDTO source) {
        if (source == null) {
            return null;
        }
        Etude etude = new Etude();
        etude.setId(source.getId());
        etude.setLibelle(source.getLibelle());
        return etude;
    }

    default Diplome map(DiplomeDTO source) {
        if (source == null) {
            return null;
        }
        Diplome diplome = new Diplome();
        diplome.setId(source.getId());
        diplome.setLibelle(source.getLibelle());
        return diplome;
    }

    default Employeur map(EmployeurDTO source) {
        if (source == null) {
            return null;
        }
        Employeur employeur = new Employeur();
        employeur.setId(source.getId());
        employeur.setNom(source.getNom());
        employeur.setEmail(source.getEmail());
        employeur.setTelephone(source.getTelephone());
        employeur.setNumero(source.getNumero());
        employeur.setRue(source.getRue());
        employeur.setVille(source.getVille());
        employeur.setProvince(source.getProvince());
        employeur.setPays(source.getPays());
        employeur.setCodePostale(source.getCodePostale());
        return employeur;
    }

    default EtudeDTO map(Etude source) {
        if (source == null) {
            return null;
        }
        EtudeDTO etudeDTO = new EtudeDTO();
        etudeDTO.setId(source.getId());
        etudeDTO.setLibelle(source.getLibelle());
        return etudeDTO;
    }

    default DiplomeDTO map(Diplome source) {
        if (source == null) {
            return null;
        }
        DiplomeDTO diplomeDTO = new DiplomeDTO();
        diplomeDTO.setId(source.getId());
        diplomeDTO.setLibelle(source.getLibelle());
        return diplomeDTO;
    }

    default EmployeurDTO map(Employeur source) {
        if (source == null) {
            return null;
        }
        EmployeurDTO employeurDTO = new EmployeurDTO();
        employeurDTO.setId(source.getId());
        employeurDTO.setNom(source.getNom());
        employeurDTO.setEmail(source.getEmail());
        employeurDTO.setTelephone(source.getTelephone());
        employeurDTO.setNumero(source.getNumero());
        employeurDTO.setRue(source.getRue());
        employeurDTO.setVille(source.getVille());
        employeurDTO.setProvince(source.getProvince());
        employeurDTO.setPays(source.getPays());
        employeurDTO.setCodePostale(source.getCodePostale());
        return employeurDTO;
    }
}

