package tn.esprit.maryem_laouiti_4cce10.service.listeners;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import tn.esprit.maryem_laouiti_4cce10.service.events.ContratConfirmeEvent;

@Component
public class ComptableListener {
    private static final Logger log = LoggerFactory.getLogger(ComptableListener.class);

    @EventListener
    public void on(ContratConfirmeEvent e) {
        log.info("[COMPTABLE] Contrat {} : montant {}", e.contrat().getId(), e.contrat().getMontantTotal());
    }
}