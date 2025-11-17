package com.devsu.hackerearth.backend.client.mapper;

import org.springframework.stereotype.Component;

import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.ClientResponseDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.model.Client;

@Component
public class ClientMapper {

    public Client toClient(ClientDto clientDto) {
        Client client = new Client();
        client.setDni(clientDto.getDni());
        client.setName(clientDto.getName());
        client.setPassword(clientDto.getPassword());
        client.setGender(clientDto.getGender());
        client.setAge(clientDto.getAge());
        client.setAddress(clientDto.getAddress());
        client.setPhone(clientDto.getPhone());
        client.setIsActive(clientDto.getIsActive());

        return client;
    }

    public ClientDto toClientDto(Client client) {
        return new ClientDto(
                client.getId(),
                client.getDni(),
                client.getName(),
                client.getPassword(),
                client.getGender(),
                client.getAge(),
                client.getAddress(),
                client.getPhone(),
                client.getIsActive());
    }

    public ClientResponseDto toClientResponseDto(Client client) {
        return new ClientResponseDto(
                client.getId(),
                client.getDni(),
                client.getName(),
                client.getGender(),
                client.getAge(),
                client.getAddress(),
                client.getPhone(),
                client.getIsActive());
    }

    public void updateClient(Client client, ClientDto clientDto) {
        client.setName(clientDto.getName());
        client.setGender(clientDto.getGender());
        client.setAddress(clientDto.getAddress());
        client.setPhone(clientDto.getPhone());
        client.setIsActive(clientDto.getIsActive());
    }

    public void updateClientStatus(Client client, PartialClientDto partialClientDto) {
        client.setIsActive(partialClientDto.getIsActive());
    }

}
