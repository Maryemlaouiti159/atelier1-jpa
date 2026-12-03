package tn.esprit.maryem_laouiti_4cce10.service;

import java.time.LocalDate;
import java.util.List;
import tn.esprit.maryem_laouiti_4cce10.entities.CategorieVehicule;
import tn.esprit.maryem_laouiti_4cce10.entities.StatutVehicule;
import tn.esprit.maryem_laouiti_4cce10.entities.Vehicule;
import tn.esprit.maryem_laouiti_4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.maryem_laouiti_4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.maryem_laouiti_4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.maryem_laouiti_4cce10.web.dto.VehiculeResumeDTO;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule assignAgence(Long idVehicule, Long idAgence);
    Vehicule unassignEquipement(Long idVehicule, Long idEquipement);
    Vehicule assignEquipement(Long idVehicule, Long idEquipement);
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);
    void vehicule_Dispo();

    void alert();
    // Keywords
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifEntre(double min, double max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // Jointures
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String nom);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}