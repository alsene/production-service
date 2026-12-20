package com.production.api.controlleur;

import com.production.api.model.DemandeConge;
import com.production.api.model.Departement;
import com.production.api.model.DepartementEmploye;
import com.production.api.model.Diplome;
import com.production.api.model.Employe;
import com.production.api.model.Employeur;
import com.production.api.model.Etude;
import com.production.api.model.Profil;
import com.production.api.model.Role;
import com.production.api.model.Utilisateur;
import com.production.api.model.dto.DemandeCongeDTO;
import com.production.api.model.dto.DepartementDTO;
import com.production.api.model.dto.DepartementEmployeDTO;
import com.production.api.model.dto.DepartementsEmpployesDTO;
import com.production.api.model.dto.DiplomeDTO;
import com.production.api.model.dto.DossierEmployeDTO;
import com.production.api.model.dto.EmployeDTO;
import com.production.api.model.dto.EmployeurDTO;
import com.production.api.model.dto.EtudeDTO;
import com.production.api.model.dto.ProfilDTO;
import com.production.api.model.dto.RoleDTO;
import com.production.api.model.dto.UtilisateurDTO;
import com.production.api.model.mapper.DemandeCongeMapper;
import com.production.api.model.mapper.DepartementEmployeMapper;
import com.production.api.model.mapper.DepartementMapper;
import com.production.api.model.mapper.DepartementsEmpployesMapper;
import com.production.api.model.mapper.DiplomeMapper;
import com.production.api.model.mapper.DossierEmployeMapper;
import com.production.api.model.mapper.EmployeMapper;
import com.production.api.model.mapper.EmployeurMapper;
import com.production.api.model.mapper.EtudeMapper;
import com.production.api.model.mapper.ProfilMapper;
import com.production.api.model.mapper.RoleMapper;
import com.production.api.model.mapper.UtilisateurMapper;
import com.production.api.service.FacadeProductionService;
import com.production.api.service.SrvDemandeConge;
import com.production.api.service.SrvDepartement;
import com.production.api.service.SrvDepartementEmploye;
import com.production.api.service.SrvDiplome;
import com.production.api.service.SrvEmploye;
import com.production.api.service.SrvEmployeur;
import com.production.api.service.SrvEtude;
import com.production.api.service.SrvProduit;
import com.production.api.service.SrvProfil;
import com.production.api.service.SrvRole;
import com.production.api.service.SrvUtilisateur;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@RequestMapping("/api/production/endpoint/administration/v1")
@Slf4j
@RequiredArgsConstructor
@Validated
public class CtrlAdministration {
    private final SrvProduit srvProduit;
    private final FacadeProductionService facadeProductionService;
    private final SrvUtilisateur srvUtilisateur;
    private final SrvProfil srvProfil;
    private final SrvEmploye srvEmploye;
    private final SrvEmployeur srvEmployeur;
    private final SrvDemandeConge srvDemandeConge;
    private final SrvDiplome srvDiplome;
    private final SrvDepartement srvDepartement;
    private final SrvDepartementEmploye srvDepartementEmploye;
    private final DepartementEmployeMapper departementEmployeMapper;
    private final DepartementsEmpployesMapper departementsEmpployesMapper;
    private final SrvRole srvRole;
    private final SrvEtude srvEtude;
    private final UtilisateurMapper utilisateurMapper;
    private final ProfilMapper profilMapper;
    private final EmployeMapper employeMapper;
    private final EmployeurMapper employeurMapper;
    private final DemandeCongeMapper demandeCongeMapper;
    private final DossierEmployeMapper dossierEmployeMapper;
    private final DiplomeMapper diplomeMapper;
    private final DepartementMapper departementMapper;
    private final RoleMapper roleMapper;
    private final EtudeMapper etudeMapper;


    @PostMapping(value = "/ajouterUtilisateur")
    public ResponseEntity<Utilisateur> ajouterUtilisateur(@RequestBody UtilisateurDTO utilisateurDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterUtilisateur called");

        utilisateurDTO.setIdUserCreation(1L);
        utilisateurDTO.setIdUserModification(1L);
        Utilisateur utilisateur = utilisateurMapper.toEntity(utilisateurDTO);
        Utilisateur addedUtilisateur = srvUtilisateur.ajouterUtilisateur(utilisateur).block();

        return ResponseEntity.ok(addedUtilisateur);
    }

    @PostMapping(value = "/modifierUtilisateur")
    public ResponseEntity<Utilisateur> modifierUtilisateur(@RequestBody UtilisateurDTO utilisateurDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierUtilisateur called");

        utilisateurDTO.setIdUserModification(1L);

        Utilisateur updatedUtilisateur = srvUtilisateur.modifierUtilisateur(utilisateurDTO).block();
        return ResponseEntity.ok(updatedUtilisateur);
    }

    @PostMapping(value = "/supprimerUtilisateur")
    public ResponseEntity<Void> supprimerUtilisateur(@RequestBody UtilisateurDTO utilisateurDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerUtilisateur called");

        srvUtilisateur.supprimerUtilisateur(utilisateurDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherUtilisateurs")
    public ResponseEntity<List<Utilisateur>> afficherUtilisateurs() {
        log.info("GET /api/production/endpoint/administration/v1/afficherUtilisateurs called");

        List<Utilisateur> utilisateurs = srvUtilisateur.getAllUtilisateursFromDB().block();
        return ResponseEntity.ok(utilisateurs);
    }

    @PostMapping(value = "/ajouterProfil")
    public ResponseEntity<Profil> ajouterProfil(@RequestBody ProfilDTO profilDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterProfil called");

        profilDTO.setIdUserCreation(1L);
        profilDTO.setIdUserModification(1L);
        Profil profil = profilMapper.toEntity(profilDTO);
        Profil addedProfil = srvProfil.ajouterProfil(profil).block();

        return ResponseEntity.ok(addedProfil);
    }

    @PostMapping(value = "/modifierProfil")
    public ResponseEntity<Profil> modifierProfil(@RequestBody ProfilDTO profilDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierProfil called");

        profilDTO.setIdUserModification(1L);

        Profil updatedProfil = srvProfil.modifierProfil(profilDTO).block();
        return ResponseEntity.ok(updatedProfil);
    }

    @PostMapping(value = "/supprimerProfil")
    public ResponseEntity<Void> supprimerProfil(@RequestBody ProfilDTO profilDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerProfil called");

        srvProfil.supprimerProfil(profilDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherProfils")
    public ResponseEntity<List<Profil>> afficherProfils() {
        log.info("GET /api/production/endpoint/administration/v1/afficherProfils called");

        List<Profil> profils = srvProfil.getAllProfilsFromDB().block();
        return ResponseEntity.ok(profils);
    }

    @PostMapping(
            value = "/ajouterDossierEmploye",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<Employe> ajouterDossierEmploye(
            @RequestPart("workflow") String workflow,
            @RequestPart(value = "cvFile", required = false)
            MultipartFile cvFile
    ) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterDossierEmploye called");
        ObjectMapper mapper = new ObjectMapper();
        try {
            DossierEmployeDTO dossierEmployeDTO = mapper.readValue(workflow, DossierEmployeDTO.class);
            EmployeDTO employeDTO = dossierEmployeMapper.toEmployeDTO(dossierEmployeDTO);

            if (cvFile != null && cvFile.getOriginalFilename() != null) {
                employeDTO.setCvData(cvFile.getOriginalFilename());
            }

            employeDTO.setIdUserCreation(1L);
            employeDTO.setIdUserModification(1L);
            Employe employe = employeMapper.toEntity(employeDTO);
            Employe addedEmploye = srvEmploye.ajouterEmploye(employe).block();

            return ResponseEntity.ok(addedEmploye);

        } catch (Exception e) {
            log.error("Erreur lors de l'ajout du dossier employe", e);
            return ResponseEntity.badRequest().build();
        }
    }


    @PostMapping(value = "/modifierDossierEmploye", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<DossierEmployeDTO> modifierDossierEmployeJson(@RequestBody DossierEmployeDTO dossierEmployeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierDossierEmploye called (json)");

        EmployeDTO employeDTO = dossierEmployeMapper.toEmployeDTO(dossierEmployeDTO);
        if (employeDTO == null || employeDTO.getId() == null) {
            return ResponseEntity.badRequest().build();
        }

        employeDTO.setIdUserModification(1L);
        Employe updatedEmploye = srvEmploye.modifierEmploye(employeDTO).block();
        EmployeDTO updatedEmployeDTO = employeMapper.toEmployeDTO(updatedEmploye);

        return ResponseEntity.ok(dossierEmployeMapper.toDossierEmployeDTO(updatedEmployeDTO));
    }

    @PostMapping(value = "/supprimerDossierEmploye")
    public ResponseEntity<Void> supprimerDossierEmploye(@RequestBody DossierEmployeDTO dossierEmployeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerDossierEmploye called");

        EmployeDTO employeDTO = dossierEmployeMapper.toEmployeDTO(dossierEmployeDTO);
        if (employeDTO == null || employeDTO.getId() == null) {
            return ResponseEntity.badRequest().build();
        }

        srvEmploye.supprimerEmploye(employeDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherDossiersEmployes")
    public ResponseEntity<List<DossierEmployeDTO>> afficherDossiersEmployes() {
        log.info("GET /api/production/endpoint/administration/v1/afficherDossiersEmployes called");

        List<Employe> employes = srvEmploye.getAllEmployesFromDB().block();
        List<EmployeDTO> employeDTOS = employeMapper.toEmployeDTOList(employes);
        List<DossierEmployeDTO> dossierEmployeDTOS = dossierEmployeMapper.toDossierEmployeDTOList(employeDTOS);
        return ResponseEntity.ok(dossierEmployeDTOS);
    }

    @GetMapping(value = "/afficherEmployes")
    public ResponseEntity<List<Employe>> afficherEmployes() {
        log.info("GET /api/production/endpoint/administration/v1/afficherEmployes called");

        List<Employe> employes = srvEmploye.getAllEmployesFromDB().block();
        return ResponseEntity.ok(employes);
    }

    @PostMapping(value = "/ajouterEmployeur")
    public ResponseEntity<Employeur> ajouterEmployeur(@RequestBody EmployeurDTO employeurDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterEmployeur called");

        employeurDTO.setIdUserCreation(1L);
        employeurDTO.setIdUserModification(1L);
        Employeur employeur = employeurMapper.toEntity(employeurDTO);
        Employeur addedEmployeur = srvEmployeur.ajouterEmployeur(employeur).block();

        return ResponseEntity.ok(addedEmployeur);
    }

    @PostMapping(value = "/modifierEmployeur")
    public ResponseEntity<Employeur> modifierEmployeur(@RequestBody EmployeurDTO employeurDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierEmployeur called");

        employeurDTO.setIdUserModification(1L);
        Employeur updatedEmployeur = srvEmployeur.modifierEmployeur(employeurDTO).block();

        return ResponseEntity.ok(updatedEmployeur);
    }

    @PostMapping(value = "/supprimerEmployeur")
    public ResponseEntity<Void> supprimerEmployeur(@RequestBody EmployeurDTO employeurDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerEmployeur called");

        srvEmployeur.supprimerEmployeur(employeurDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherEmployeurs")
    public ResponseEntity<List<Employeur>> afficherEmployeurs() {
        log.info("GET /api/production/endpoint/administration/v1/afficherEmployeurs called");

        List<Employeur> employeurs = srvEmployeur.getAllEmployeursFromDB().block();
        return ResponseEntity.ok(employeurs);
    }


    @PostMapping(value = "/ajouterDemandeConge")
    public ResponseEntity<DemandeConge> ajouterDemandeConge(@RequestBody DemandeCongeDTO demandeCongeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterDemandeConge called");

        demandeCongeDTO.setIdUserCreation(1L);
        demandeCongeDTO.setIdUserModification(1L);
        DemandeConge demandeConge = demandeCongeMapper.toEntity(demandeCongeDTO);
        DemandeConge addedDemandeConge = srvDemandeConge.ajouterConge(demandeConge).block();
        return ResponseEntity.ok(addedDemandeConge);
    }

    @PostMapping(value = "/modifierDemandeConge")
    public ResponseEntity<DemandeConge> modifierDemandeConge(@RequestBody DemandeCongeDTO demandeCongeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierDemandeConge called");

        demandeCongeDTO.setIdUserModification(1L);
        DemandeConge updatedDemandeConge = srvDemandeConge.modifierConge(demandeCongeDTO).block();

        return ResponseEntity.ok(updatedDemandeConge);
    }

    @PostMapping(value = "/supprimerDemandeConge")
    public ResponseEntity<Void> supprimerConge(@RequestBody DemandeCongeDTO demandeCongeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerDemandeConge called");

        srvDemandeConge.supprimerConge(demandeCongeDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherDemandesConge")
    public ResponseEntity<List<DemandeConge>> afficherDemandeConges() {
        log.info("GET /api/production/endpoint/administration/v1/afficherDemandeConges called");

        List<DemandeConge> demandeConges = srvDemandeConge.getAllCongesFromDB().block();
        return ResponseEntity.ok(demandeConges);
    }


    @PostMapping(value = "/ajouterDiplome")
    public ResponseEntity<Diplome> ajouterDiplome(@RequestBody DiplomeDTO diplomeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterDiplome called");

        diplomeDTO.setIdUserCreation(1L);
        diplomeDTO.setIdUserModification(1L);
        Diplome diplome = diplomeMapper.toEntity(diplomeDTO);
        Diplome addedDiplome = srvDiplome.ajouterDiplome(diplome).block();

        return ResponseEntity.ok(addedDiplome);
    }

    @PostMapping(value = "/modifierDiplome")
    public ResponseEntity<Diplome> modifierDiplome(@RequestBody DiplomeDTO diplomeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierDiplome called");

        diplomeDTO.setIdUserModification(1L);
        Diplome updatedDiplome = srvDiplome.modifierDiplome(diplomeDTO).block();

        return ResponseEntity.ok(updatedDiplome);
    }

    @PostMapping(value = "/supprimerDiplome")
    public ResponseEntity<Void> supprimerDiplome(@RequestBody DiplomeDTO diplomeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerDiplome called");

        srvDiplome.supprimerDiplome(diplomeDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherDiplomes")
    public ResponseEntity<List<Diplome>> afficherDiplomes() {
        log.info("GET /api/production/endpoint/administration/v1/afficherDiplomes called");

        List<Diplome> diplomes = srvDiplome.getAllDiplomesFromDB().block();
        return ResponseEntity.ok(diplomes);
    }

    @PostMapping(value = "/ajouterDepartement")
    public ResponseEntity<Departement> ajouterDepartement(@RequestBody DepartementDTO departementDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterDepartement called");

        departementDTO.setIdUserCreation(1L);
        departementDTO.setIdUserModification(1L);
        Departement departement = departementMapper.toEntity(departementDTO);
        Departement addedDepartement = srvDepartement.ajouterDepartement(departement).block();

        return ResponseEntity.ok(addedDepartement);
    }

    @PostMapping(value = "/modifierDepartement")
    public ResponseEntity<Departement> modifierDepartement(@RequestBody DepartementDTO departementDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierDepartement called");

        departementDTO.setIdUserModification(1L);
        Departement updatedDepartement = srvDepartement.modifierDepartement(departementDTO).block();

        return ResponseEntity.ok(updatedDepartement);
    }

    @PostMapping(value = "/supprimerDepartement")
    public ResponseEntity<Void> supprimerDepartement(@RequestBody DepartementDTO departementDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerDepartement called");

        srvDepartement.supprimerDepartement(departementDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherDepartements")
    public ResponseEntity<List<Departement>> afficherDepartements() {
        log.info("GET /api/production/endpoint/administration/v1/afficherDepartements called");

        List<Departement> departements = srvDepartement.getAllDepartementsFromDB().block();
        return ResponseEntity.ok(departements);
    }

    @PostMapping(value = "/ajouterDepartementEmploye")
    public ResponseEntity<DepartementEmploye> ajouterDepartementEmploye(@RequestBody DepartementEmployeDTO departementEmployeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterDepartementEmploye called");
        departementEmployeDTO.setIdUserCreation(1L);
        departementEmployeDTO.setIdUserModification(1L);
        DepartementEmploye departementEmploye = departementEmployeMapper.toEntity(departementEmployeDTO);
        DepartementEmploye added = srvDepartementEmploye.ajouterDepartementEmploye(departementEmploye).block();
        return ResponseEntity.ok(added);
    }
    @PostMapping(value = "/modifierDepartementEmploye")
    public ResponseEntity<DepartementEmploye> modifierDepartementEmploye(@RequestBody DepartementEmployeDTO departementEmployeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierDepartementEmploye called");
        departementEmployeDTO.setIdUserModification(1L);
        DepartementEmploye updated = srvDepartementEmploye.modifierDepartementEmploye(departementEmployeDTO).block();
        return ResponseEntity.ok(updated);
    }
    @PostMapping(value = "/supprimerDepartementEmploye")
    public ResponseEntity<Void> supprimerDepartementEmploye(@RequestBody DepartementEmployeDTO departementEmployeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerDepartementEmploye called");
        srvDepartementEmploye.supprimerDepartementEmploye(departementEmployeDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherDepartementEmployes")
    public ResponseEntity<List<DepartementEmploye>> afficherDepartementEmployes() {
        log.info("GET /api/production/endpoint/administration/v1/afficherDepartementEmployes called");
        List<DepartementEmploye> departementEmployes = srvDepartementEmploye.getAllDepartementEmployesFromDB().block();
        return ResponseEntity.ok(departementEmployes);
    }

    @GetMapping(value = "/afficherResponsableDepartements")
    public ResponseEntity<List<DepartementsEmpployesDTO>> afficherResponsableDepartements() {
        log.info("GET /api/production/endpoint/administration/v1/afficherResponsableDepartements called");
        List<Departement> departements = srvDepartement.getAllDepartementsFromDB().block();
        List<Employe> employes = srvEmploye.getAllEmployesFromDB().block();
        List<DepartementEmploye> departementEmployes = srvDepartementEmploye.getAllDepartementEmployesFromDB().block();
        return ResponseEntity.ok(departementsEmpployesMapper.toDtoList(departements, departementEmployes, employes));
    }

    @PostMapping(value = "/ajouterRole")
    public ResponseEntity<Role> ajouterRole(@RequestBody RoleDTO roleDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterRole called");

        roleDTO.setIdUserCreation(1L);
        roleDTO.setIdUserModification(1L);
        Role role = roleMapper.toEntity(roleDTO);
        Role addedRole = srvRole.ajouterRole(role).block();

        return ResponseEntity.ok(addedRole);
    }

    @PostMapping(value = "/modifierRole")
    public ResponseEntity<Role> modifierRole(@RequestBody RoleDTO roleDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierRole called");

        roleDTO.setIdUserModification(1L);
        Role updatedRole = srvRole.modifierRole(roleDTO).block();

        return ResponseEntity.ok(updatedRole);
    }

    @PostMapping(value = "/supprimerRole")
    public ResponseEntity<Void> supprimerRole(@RequestBody RoleDTO roleDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerRole called");

        srvRole.supprimerRole(roleDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherRoles")
    public ResponseEntity<List<Role>> afficherRoles() {
        log.info("GET /api/production/endpoint/administration/v1/afficherRoles called");

        List<Role> roles = srvRole.getAllRolesFromDB().block();
        return ResponseEntity.ok(roles);
    }

    @PostMapping(value = "/ajouterEtude")
    public ResponseEntity<Etude> ajouterEtude(@RequestBody EtudeDTO etudeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/ajouterEtude called");

        etudeDTO.setIdUserCreation(1L);
        etudeDTO.setIdUserModification(1L);
        Etude etude = etudeMapper.toEntity(etudeDTO);
        Etude addedEtude = srvEtude.ajouterEtude(etude).block();

        return ResponseEntity.ok(addedEtude);
    }

    @PostMapping(value = "/modifierEtude")
    public ResponseEntity<Etude> modifierEtude(@RequestBody EtudeDTO etudeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/modifierEtude called");

        etudeDTO.setIdUserModification(1L);
        Etude updatedEtude = srvEtude.modifierEtude(etudeDTO).block();

        return ResponseEntity.ok(updatedEtude);
    }

    @PostMapping(value = "/supprimerEtude")
    public ResponseEntity<Void> supprimerEtude(@RequestBody EtudeDTO etudeDTO) {
        log.info("POST /api/production/endpoint/administration/v1/supprimerEtude called");

        srvEtude.supprimerEtude(etudeDTO.getId()).block();
        return ResponseEntity.ok().build();
    }

    @GetMapping(value = "/afficherEtudes")
    public ResponseEntity<List<Etude>> afficherEtudes() {
        log.info("GET /api/production/endpoint/administration/v1/afficherEtudes called");

        List<Etude> etudes = srvEtude.getAllEtudesFromDB().block();
        return ResponseEntity.ok(etudes);
    }
}
