package com.devsu.hackerearth.backend.account.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.devsu.hackerearth.backend.account.dto.ClientResponseDto;

@Component
public class ClientRestClient {

    private final RestTemplate restTemplate;

    public ClientRestClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public final String BASE_URL_CLIENT_MICROSERVICE = "http://localhost:8001/api/clients";

    public ClientResponseDto getClientById(Long id) {
        String url = BASE_URL_CLIENT_MICROSERVICE + "/" + id;
        return restTemplate.getForObject(url, ClientResponseDto.class);
    }

}
