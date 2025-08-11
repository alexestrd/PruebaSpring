package com.mifel.PruebaMifel.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mifel.PruebaMifel.config.RestClientConfig;
import com.mifel.PruebaMifel.service.ApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientResponseException;

@Service
public class ApiServiceImpl implements ApiService {

    private final RestClientConfig restClientConfig;

    public ApiServiceImpl(RestClientConfig restClientConfig) {
        this.restClientConfig = restClientConfig;
    }

    @Override
    public JsonNode getPokeApi(){
        String url = "https://pokeapi.co/api/v2/pokemon/ditto";
        try{
            ResponseEntity<JsonNode> resp = restClientConfig.restTemplate().getForEntity(url, JsonNode.class);
            return resp.getBody();
        }catch (RestClientResponseException e){
            throw new PokeApiException(e.getRawStatusCode(), e.getResponseBodyAsString());
        }
    }

    public static class PokeApiException extends RuntimeException {
        private final int status;
        private final String body;
        public PokeApiException(int status, String body) {
            super("PokeAPI error: " + status);
            this.status = status; this.body = body;
        }
        public int getStatus() { return status; }
        public String getBody() { return body; }
    }
}
