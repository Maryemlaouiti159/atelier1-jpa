package tn.esprit.maryem_laouiti_4cce10.service.listeners;

import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import tn.esprit.maryem_laouiti_4cce10.service.events.ContratConfirmeEvent;

@Component
public class AuditListener {
    private static final Logger log = LoggerFactory.getLogger(AuditListener.class);

    @EventListener
    public void on(ContratConfirmeEvent e) {
        log.info("[AUDIT] {} - contrat {} pour le client {}", LocalDateTime.now(), e.contrat().getId(), e.client().getId());
    }
}