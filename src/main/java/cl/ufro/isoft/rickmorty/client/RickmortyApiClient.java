package cl.ufro.isoft.rickmorty.client;

import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.CharacterExternalDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Component
public class RickmortyApiClient {

    private final RestClient restClient;

    public RickmortyApiClient(RestClient rickMortyRestClient) {
        this.restClient = rickMortyRestClient;
    }

    @Cacheable("characters1To100")
    public List<CharacterExternalDto> fetchCharacters1To100() {
        String ids = IntStream.rangeClosed(1, 100)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));

        List<CharacterExternalDto> response = restClient.get()
                .uri("/character/{ids}", ids)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        return response != null ? response : Collections.emptyList();
    }
}
