package com.devsu.hackerearth.backend.client.service;

import java.util.List;

import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.ClientResponseDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;

public interface ClientService {

	public List<ClientDto> getAll();

	public ClientDto getById(Long id);

	public ClientResponseDto create(ClientDto clientDto);

	public ClientResponseDto update(Long id, ClientDto clientDto);

	public ClientResponseDto partialUpdate(Long id, PartialClientDto partialClientDto);

	public void deleteById(Long id);
}
