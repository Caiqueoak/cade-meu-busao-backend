package com.caiqueoak.cade_meu_busao.repositories;

import com.caiqueoak.cade_meu_busao.config.SPTransConfig;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Repository
public class BusRepository {
    private final SPTransConfig config;
    private final RestClient restClient;

    public BusRepository(SPTransConfig config, RestClient.Builder builder) {
        this.config = config;
        this.restClient = builder.baseUrl(config.getUrl()).build();
    }

    public PositionResponse getBusPosition(String line) {
        Object response =  this.restClient.get()
                .uri("/Posicao/Linha?codigoLinha=" + line)
                .retrieve() // Execute the request and retrieve the response
                .body(PositionResponse.class);
    }
}
