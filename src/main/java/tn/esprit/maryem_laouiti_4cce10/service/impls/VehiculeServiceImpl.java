package tn.esprit.maryem_laouiti_4cce10.service.impls;

import java.util.List;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.maryem_laouiti_4cce10.entities.Agence;
import tn.esprit.maryem_laouiti_4cce10.entities.Equipement;
import tn.esprit.maryem_laouiti_4cce10.entities.Vehicule;
import tn.esprit.maryem_laouiti_4cce10.exception.ResourceNotFoundException;
import tn.esprit.maryem_laouiti_4cce10.repository.IAgenceRepository;
import tn.esprit.maryem_laouiti_4cce10.repository.IEquipementRepository;
import tn.esprit.maryem_laouiti_4cce10.repository.IVehiculeRepository;
import tn.esprit.maryem_laouiti_4cce10.service.IVehiculeService;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;    @Override
    public Vehicule create(Vehicule vehicule) {
        if (vehicule.getId() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        verifier(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }
    @Transactional
    @Override
    public Vehicule assignAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findById(idVehicule);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }
    @Transactional
    @Override
    public Vehicule assignEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));

        boolean dejaAffecte = vehicule.getEquipements().stream()
                .anyMatch(e -> e.getId().equals(idEquipement));
        if (dejaAffecte) {
            throw new IllegalArgumentException("Cet équipement est déjà affecté à ce véhicule");
        }

        vehicule.getEquipements().add(equipement);
        return vehiculeRepository.save(vehicule);
    }

    @Transactional
    @Override
    public Vehicule unassignEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findById(idVehicule);

        if (!equipementRepository.existsById(idEquipement)) {
            throw new ResourceNotFoundException("Equipement", idEquipement);
        }

        boolean retire = vehicule.getEquipements()
                .removeIf(e -> e.getId().equals(idEquipement));
        if (!retire) {
            throw new IllegalArgumentException("Cet équipement n'est pas associé au véhicule");
        }

        return vehiculeRepository.save(vehicule);
    }
    @Transactional
    @Override
    public Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence) {
        if (vehicule.getId() != null) {
            throw new IllegalArgumentException("Un nouveau véhicule ne doit pas avoir d'identifiant");
        }
        verifier(vehicule);

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));

        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> findAll() {
        return vehiculeRepository.findAll();
    }

    @Transactional
    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        verifier(vehicule);
        Vehicule existant = findById(id);
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setPrixJour(vehicule.getPrixJour());
        return vehiculeRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    private void verifier(Vehicule vehicule) {
        if (vehicule.getPrixJour() < 0) {
            throw new IllegalArgumentException("Le prix par jour ne peut pas être négatif");
        }
    }


}