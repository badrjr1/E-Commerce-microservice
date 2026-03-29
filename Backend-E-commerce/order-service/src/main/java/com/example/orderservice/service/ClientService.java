package com.example.orderservice.service;

import com.example.orderservice.dto.ClientDto;
import com.example.orderservice.dto.converter.ClientConverter;
import com.example.orderservice.model.Client;
import com.example.orderservice.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService implements IClientService {
    @Autowired
    private ClientRepository clientRepository;

    @Override
    public Client saveClient(ClientDto clientDto) {
        return clientRepository.save(ClientConverter.toModel(clientDto));
    }

    @Override
    public List<ClientDto> getAllClients() {
        List<Client> list = clientRepository.findAll();
        return ClientConverter.toListDto(list);
    }

    @Override
    public ClientDto getClientById(Long id) {
        Client clientfound = clientRepository.getById(id);
        if (clientfound == null) {
            throw new RuntimeException("Client not found");
        }
        return ClientConverter.toDto(clientfound);
    }
}
