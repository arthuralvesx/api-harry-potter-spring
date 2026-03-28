package com.apiHarryPotter.apiHarryPotter.Client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import com.apiHarryPotter.apiHarryPotter.Model.Personagem;

@Component
public class HarryPotterClient {

    private final String URL = "https://hp-api.onrender.com/api/characters";

    public Personagem[] buscarPersonagens() {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(URL, Personagem[].class);
    }
}
