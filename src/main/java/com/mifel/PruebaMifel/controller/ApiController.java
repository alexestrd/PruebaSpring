package com.mifel.PruebaMifel.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.mifel.PruebaMifel.service.ApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pokeapi")
public class ApiController {

    private ApiService apiService;

    public ApiController(ApiService apiService) {
        this.apiService = apiService;
    }

    @GetMapping
    public ResponseEntity<JsonNode> getPokeApi() {
        return ResponseEntity.ok(apiService.getPokeApi());
    }
}
