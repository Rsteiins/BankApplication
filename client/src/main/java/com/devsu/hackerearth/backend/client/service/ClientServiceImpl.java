package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.client.mapper.ClientMapper;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.ClientResponseDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

import com.devsu.hackerearth.backend.client.exception.ClientNotFoundException;

@Service
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;
	private final ClientMapper clientMapper;

	public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
		this.clientRepository = clientRepository;
		this.clientMapper = clientMapper;
	}

	private Client findClientOrThrowNotFound(Long id) {
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ClientNotFoundException("Client: " + id + " not  found"));
		return client;
	}

	@Override
	public List<ClientDto> getAll() {
		return clientRepository.findAll().stream().map(clientMapper::toClientDto).collect(Collectors.toList());
	}

	@Override
	public ClientDto getById(Long id) {
		Client client = this.findClientOrThrowNotFound(id);
		return clientMapper.toClientDto(client);
	}

	@Override
	public ClientResponseDto create(ClientDto clientDto) {
		Client client = clientMapper.toClient(clientDto);
		Client clientSaved = clientRepository.save(client);
		return clientMapper.toClientResponseDto(clientSaved);
	}

	@Override
	public ClientResponseDto update(Long id, ClientDto clientDto) {
		Client client = this.findClientOrThrowNotFound(id);
		clientMapper.updateClient(client, clientDto);
		Client clientUpdated = clientRepository.save(client);
		return clientMapper.toClientResponseDto(clientUpdated);
	}

	@Override
	public ClientResponseDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		Client client = this.findClientOrThrowNotFound(id);
		clientMapper.updateClientStatus(client, partialClientDto);
		Client clientUpdated = clientRepository.save(client);
		return clientMapper.toClientResponseDto(clientUpdated);
	}

	@Override
	public void deleteById(Long id) {
		// just for testing
		Client client = this.findClientOrThrowNotFound(id);
		clientRepository.delete(client);
	}
}
