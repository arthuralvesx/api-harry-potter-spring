package com.apiHarryPotter.apiHarryPotter.Service;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;
import com.apiHarryPotter.apiHarryPotter.Client.HarryPotterClient;
import com.apiHarryPotter.apiHarryPotter.Model.Personagem;

@Service
public class PersonagemService {
    private final HarryPotterClient client;

    public PersonagemService(HarryPotterClient client) {
        this.client = client;
    }

    public List<Personagem> listarPersonagens() {
        return Arrays.asList(client.buscarPersonagens());
    }

    public Personagem buscarPorNome(String nome) {
        return Arrays.stream(client.buscarPersonagens())
        .filter(p -> p.getName() != null &&
        p.getName().equalsIgnoreCase(nome))
        .findFirst()
        .orElse(null);
    }
}
