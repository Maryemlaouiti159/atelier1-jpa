package tn.esprit.maryem_laouiti_4cce10.service.impls;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import tn.esprit.maryem_laouiti_4cce10.entities.Contrat;
import tn.esprit.maryem_laouiti_4cce10.entities.ModePaiement;
import tn.esprit.maryem_laouiti_4cce10.entities.Reservation;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.maryem_laouiti_4cce10.repository.IReservationRepository;
import tn.esprit.maryem_laouiti_4cce10.service.IConfirmationReservationService;
import tn.esprit.maryem_laouiti_4cce10.service.IContratService;
import tn.esprit.maryem_laouiti_4cce10.service.events.ContratConfirmeEvent;

import java.time.LocalDate;

@Service
public class ConfirmationReservationServiceImpl implements IConfirmationReservationService {

    private final IReservationRepository reservationRepository;
    private final IContratService contratService;
    private final ApplicationEventPublisher publisher;

    public ConfirmationReservationServiceImpl(IReservationRepository reservationRepository,
                                              IContratService contratService,
                                              ApplicationEventPublisher publisher) {
        this.reservationRepository = reservationRepository;
        this.contratService = contratService;
        this.publisher = publisher;
    }

    @Override
    @Transactional
    public Contrat confirmer(Long reservationId, ModePaiement mode, String codePromo, String canal) {
        Reservation r = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException("Réservation introuvable : " + reservationId));

        Contrat c = new Contrat();
        c.setReservation(r);
        c.setDateSignature(LocalDate.now());
        c.setMontantTotal(0);   // simplification : le calcul du prix n'est pas l'objet de la mission 4

        Contrat cree = contratService.create(c);

        publisher.publishEvent(new ContratConfirmeEvent(cree, r.getClient(), canal));
        return cree;
    }
}