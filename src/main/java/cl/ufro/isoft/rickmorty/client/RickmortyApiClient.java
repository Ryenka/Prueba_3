package cl.ufro.isoft.rickmorty.client;

import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.CharacterExternalDto;
import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.CharacterStatusExternalDto;
import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.LocationExternalDto;
import cl.ufro.isoft.rickmorty.exception.LocationNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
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

    // Desafío 1: Personajes del 1 al 100 en una sola petición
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

    // Desafío 3: Ubicación por ID
    @Cacheable(value = "locationById", key = "#id")
    public LocationExternalDto fetchLocationById(Integer id) {
        try {
            return restClient.get()
                    .uri("/location/{id}", id)
                    .retrieve()
                    .body(LocationExternalDto.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new LocationNotFoundException(id);
        }
    }

    // Desafío 3: Estado de residentes en lote
    @Cacheable(value = "charactersStatusByIds", key = "#ids")
    public List<CharacterStatusExternalDto> fetchCharactersStatusByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        if (ids.size() == 1) {
            CharacterStatusExternalDto single = restClient.get()
                    .uri("/character/{id}", ids.get(0))
                    .retrieve()
                    .body(CharacterStatusExternalDto.class);
            return single != null ? List.of(single) : Collections.emptyList();
        }

        String joinedIds = ids.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(","));

        List<CharacterStatusExternalDto> response = restClient.get()
                .uri("/character/{ids}", joinedIds)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        return response != null ? response : Collections.emptyList();
    }
}
