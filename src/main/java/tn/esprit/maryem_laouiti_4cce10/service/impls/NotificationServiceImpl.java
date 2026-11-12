package tn.esprit.maryem_laouiti_4cce10.service.impls;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tn.esprit.maryem_laouiti_4cce10.entities.Client;
import tn.esprit.maryem_laouiti_4cce10.service.INotificationService;

@Service
public class NotificationServiceImpl implements INotificationService {
    private static final Logger log = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Override
    public void notifier(Client client, String canal, String message) {
        log.info("[NOTIF {}] client {} : {}", canal, client.getId(), message);
    }
}