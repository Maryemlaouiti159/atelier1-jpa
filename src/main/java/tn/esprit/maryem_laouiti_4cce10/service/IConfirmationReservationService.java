package tn.esprit.maryem_laouiti_4cce10.service;

import tn.esprit.maryem_laouiti_4cce10.entities.Contrat;
import tn.esprit.maryem_laouiti_4cce10.entities.ModePaiement;

public interface IConfirmationReservationService {
    Contrat confirmer(Long reservationId, ModePaiement mode, String codePromo, String canal);
}