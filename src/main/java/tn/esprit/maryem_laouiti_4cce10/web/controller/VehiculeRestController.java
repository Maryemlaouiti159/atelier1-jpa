package tn.esprit.maryem_laouiti_4cce10.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.maryem_laouiti_4cce10.entities.CategorieVehicule;
import tn.esprit.maryem_laouiti_4cce10.entities.StatutVehicule;
import tn.esprit.maryem_laouiti_4cce10.entities.Vehicule;
import tn.esprit.maryem_laouiti_4cce10.service.IVehiculeService;
import tn.esprit.maryem_laouiti_4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.maryem_laouiti_4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.maryem_laouiti_4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.maryem_laouiti_4cce10.web.dto.VehiculeResumeDTO;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion des véhicules")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister les véhicules ")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule trouvé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Créer un véhicule")
    @ApiResponse(responseCode = "201", description = "Véhicule créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @ApiResponse(responseCode = "409", description = "Immatriculation déjà utilisée")
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @Operation(summary = "Modifier un véhicule")
    @ApiResponse(responseCode = "200", description = "Véhicule modifié")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PutMapping("/{id}")
    public Vehicule update(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
                           @RequestBody Vehicule vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @Operation(summary = "Supprimer un véhicule")
    @ApiResponse(responseCode = "204", description = "Véhicule supprimé")
    @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        vehiculeService.deleteById(id);
    }

    @Operation(summary = "Créer un véhicule et l'affecter à une agence")
    @ApiResponse(responseCode = "201", description = "Véhicule créé et affecté à l'agence")
    @ApiResponse(responseCode = "404", description = "Agence introuvable")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @PostMapping("/agence/{idAgence}")
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicule addAndAssignAgence(@RequestBody Vehicule vehicule,
                                       @Parameter(description = "Identifiant de l'agence") @PathVariable Long idAgence) {
        return vehiculeService.addAndAssignAgence(vehicule, idAgence);
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponse(responseCode = "200", description = "Véhicule affecté à l'agence")
    @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule assignAgence(@Parameter(description = "Identifiant du véhicule") @PathVariable Long idVehicule,
                                 @Parameter(description = "Identifiant de l'agence") @PathVariable Long idAgence) {
        return vehiculeService.assignAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponse(responseCode = "200", description = "Équipement affecté")
    @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    @ApiResponse(responseCode = "400", description = "Équipement déjà affecté")
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule assignEquipement(@Parameter(description = "Identifiant du véhicule") @PathVariable Long idVehicule,
                                     @Parameter(description = "Identifiant de l'équipement") @PathVariable Long idEquipement) {
        return vehiculeService.assignEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Retirer un équipement d'un véhicule")
    @ApiResponse(responseCode = "200", description = "Équipement retiré")
    @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    @ApiResponse(responseCode = "400", description = "Équipement non associé au véhicule")
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public Vehicule unassignEquipement(@Parameter(description = "Identifiant du véhicule") @PathVariable Long idVehicule,
                                       @Parameter(description = "Identifiant de l'équipement") @PathVariable Long idEquipement) {
        return vehiculeService.unassignEquipement(idVehicule, idEquipement);
    }

    // ===== Étape 6 : Keywords =====

    @Operation(summary = "K1 : véhicules d'une marque")
    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @Operation(summary = "K2 : véhicules d'une catégorie et d'un statut")
    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @Operation(summary = "K3 : tarif entre min et max, trié par tarif croissant")
    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarif(@PathVariable double min, @PathVariable double max) {
        return vehiculeService.findByTarifEntre(min, max);
    }

    @Operation(summary = "K4 : modèle contenant un mot-clé ")
    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContenant(motCle);
    }

    @Operation(summary = "K5 : véhicules d'une liste de catégories")
    @GetMapping("/recherche/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @Operation(summary = "K6 : une immatriculation existe-t-elle déjà ?")
    @GetMapping("/recherche/existe/{immatriculation}")
    public boolean existe(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @Operation(summary = "K7 : nombre de véhicules dans un statut")
    @GetMapping("/recherche/count/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @Operation(summary = "K8 : les 3 véhicules les moins chers")
    @GetMapping("/recherche/moins-chers")
    public List<VehiculeResumeDTO> troisMoinsChers() {
        return vehiculeService.findTroisMoinsChers();
    }

    @Operation(summary = "K9 : véhicules d'une agence")
    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @Operation(summary = "K10 : véhicules sans agence")
    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> sansAgence() {
        return vehiculeService.findSansAgence();
    }

    // ===== Étape 7 : Jointures =====

    @Operation(summary = "J1 : véhicules des agences d'une ville")
    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @Operation(summary = "J2 : véhicules possédant un équipement")
    @GetMapping("/equipement/{nom}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String nom) {
        return vehiculeService.findByEquipement(nom);
    }

    @Operation(summary = "J3 : véhicules avec au moins N équipements")
    @GetMapping("/equipements/au-moins/{n}")
    public List<VehiculeResumeDTO> auMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @Operation(summary = "J4 : véhicules déjà réservés par un client")
    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> reservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @Operation(summary = "J5 : véhicules jamais réservés")
    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> jamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @Operation(summary = "J6 : véhicules en maintenance à une date")
    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> enMaintenance(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @Operation(summary = "J8 : nombre de véhicules par agence")
    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}