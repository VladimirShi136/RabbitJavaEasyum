package ru.easyum.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.easyum.domain.Client;
import ru.easyum.repostory.ClientRepository;

import java.util.List;

@Slf4j
@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;
    private final RabbitMqService rabbitMqService;

    public ClientServiceImpl(ClientRepository clientRepository, RabbitMqService rabbitMqService) {
        this.clientRepository = clientRepository;
        this.rabbitMqService = rabbitMqService;
    }

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public void saveAndSendForApprove(Client client) {
        log.info("[mainService] сохраняем клиента и отправляем на проверку: {}", client);
        // сохраняем клиента в БД
        clientRepository.save(client);
        // отправляем в очередь namedService
        rabbitMqService.sendClientToNamed(client);
    }

    @Override
    public void deleteById(Long id) {
        log.info("[mainService] удаляем клиента с id: {}", id);
        clientRepository.deleteById(id);
    }
}