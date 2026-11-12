package tn.esprit.maryem_laouiti_4cce10.service;

import tn.esprit.maryem_laouiti_4cce10.entities.Client;

public interface INotificationService {
    void notifier(Client client, String canal, String message);
}