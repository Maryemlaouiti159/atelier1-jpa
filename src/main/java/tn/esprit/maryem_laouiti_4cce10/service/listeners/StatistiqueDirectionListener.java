package tn.esprit.maryem_laouiti_4cce10.service.listeners;

import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import tn.esprit.maryem_laouiti_4cce10.service.events.ContratConfirmeEvent;

@Component
public class StatistiqueDirectionListener {
    private static final Logger log = LoggerFactory.getLogger(StatistiqueDirectionListener.class);
    private final AtomicInteger nbContrats = new AtomicInteger();

    @EventListener
    public void on(ContratConfirmeEvent e) {
        log.info("[DIRECTION] Contrats confirmés : {}", nbContrats.incrementAndGet());
    }
}