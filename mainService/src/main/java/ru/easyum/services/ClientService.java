package ru.easyum.services;

import ru.easyum.domain.Client;
import java.util.List;

public interface ClientService {
    List<Client> findAll();
    Client save(Client client);
    void saveAndSendForApprove(Client client);
    void deleteById(Long id);
}