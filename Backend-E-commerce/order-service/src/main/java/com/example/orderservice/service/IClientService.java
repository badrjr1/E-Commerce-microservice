package com.example.orderservice.service;

import com.example.orderservice.dto.ClientDto;
import com.example.orderservice.model.Client;

import java.util.List;

public interface IClientService {
    Client saveClient(ClientDto clientDto);

    List<ClientDto> getAllClients();

    ClientDto getClientById(Long id);
}
