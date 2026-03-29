package com.example.orderservice.dto.converter;

import com.example.orderservice.dto.ClientDto;
import com.example.orderservice.model.Client;

import java.util.ArrayList;
import java.util.List;

public class ClientConverter {
    public static ClientDto toDto(Client client) {
        if (client == null || client.getId() == null)
            return null;
        ClientDto clientDto = new ClientDto();
        clientDto.setId(client.getId());
        clientDto.setNom(client.getNom());
        clientDto.setPrenom(client.getPrenom());
        clientDto.setEmail(client.getEmail());
        return clientDto;
    }

    public static Client toModel(ClientDto clientDto) {
        Client client = new Client();
        client.setNom(clientDto.getNom());
        client.setPrenom(clientDto.getPrenom());
        client.setEmail(clientDto.getEmail());
        return client;
    }

    public static List<ClientDto> toListDto(List<Client> clients) {
        List<ClientDto> listDto = new ArrayList<>();
        for (Client client : clients) {
            listDto.add(toDto(client));
        }
        return listDto;
    }
}
