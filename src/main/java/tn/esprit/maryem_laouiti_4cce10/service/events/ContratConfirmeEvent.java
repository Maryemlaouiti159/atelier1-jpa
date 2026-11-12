package tn.esprit.maryem_laouiti_4cce10.service.events;

import tn.esprit.maryem_laouiti_4cce10.entities.Client;
import tn.esprit.maryem_laouiti_4cce10.entities.Contrat;

public record ContratConfirmeEvent(Contrat contrat, Client client, String canal) {}