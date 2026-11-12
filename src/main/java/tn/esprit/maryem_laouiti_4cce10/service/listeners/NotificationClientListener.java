package tn.esprit.maryem_laouiti_4cce10.service.listeners;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import tn.esprit.maryem_laouiti_4cce10.service.INotificationService;
import tn.esprit.maryem_laouiti_4cce10.service.events.ContratConfirmeEvent;

@Component
public class NotificationClientListener {
    private final INotificationService notificationService;

    public NotificationClientListener(INotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void on(ContratConfirmeEvent e) {
        notificationService.notifier(e.client(), e.canal(), "Contrat " + e.contrat().getId() + " confirmé");
    }
}