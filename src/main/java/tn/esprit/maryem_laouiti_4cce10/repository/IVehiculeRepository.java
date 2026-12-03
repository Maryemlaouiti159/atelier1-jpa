package tn.esprit.maryem_laouiti_4cce10.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.maryem_laouiti_4cce10.entities.CategorieVehicule;
import tn.esprit.maryem_laouiti_4cce10.entities.StatutVehicule;
import tn.esprit.maryem_laouiti_4cce10.entities.Vehicule;
import tn.esprit.maryem_laouiti_4cce10.web.dto.NbVehiculesAgenceDTO;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Étape 6 : Keywords =====
    List<Vehicule> findByMarque(String marque);                                                  // K1
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut); // K2
    List<Vehicule> findByPrixJourBetweenOrderByPrixJourAsc(double min, double max);              // K3
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);                              // K4
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);                        // K5
    boolean existsByImmatriculation(String immatriculation);                                     // K6
    long countByStatut(StatutVehicule statut);                                                   // K7
    List<Vehicule> findTop3ByOrderByPrixJourAsc();                                               // K8
    List<Vehicule> findByAgence_Id(Long agenceId);                                               // K9
    List<Vehicule> findByAgenceIsNull();                                                         // K10

    // ===== Étape 7 : Jointures =====
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE LOWER(a.adresse) LIKE LOWER(CONCAT('%', :ville, '%'))")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);                              // J1

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.nom = :nom")
    List<Vehicule> findByEquipement(@Param("nom") String nom);                                   // J2

    @Query("""
            SELECT v FROM Vehicule v JOIN v.equipements e
            GROUP BY v
            HAVING COUNT(e) >= :n
            """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);                              // J3

    @Query("""
            SELECT DISTINCT v FROM Vehicule v
            JOIN v.reservations r JOIN r.client c
            WHERE c.id = :clientId
            """)
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);                      // J4

    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findJamaisReserves();                                                         // J5

    @Query("""
            SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m
            WHERE m.dateMaintenance = :date
            """)
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);                           // J6

    @Query("""
            SELECT v FROM Vehicule v
            LEFT JOIN FETCH v.agence
            LEFT JOIN FETCH v.equipements
            WHERE v.id = :id
            """)
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);                            // J7

    @Query("""
            SELECT new tn.esprit.maryem_laouiti_4cce10.web.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v))
            FROM Agence a LEFT JOIN a.vehicules v
            GROUP BY a.id, a.nom
            """)
    List<NbVehiculesAgenceDTO> compterParAgence();
    @Query("SELECT COUNT(v) FROM Vehicule v WHERE v.statut = :statut")
    long countVehicule(@Param("statut") StatutVehicule statut);// J8
}