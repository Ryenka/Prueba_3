package cl.ufro.isoft.rickmorty.client;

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

@Component
public class RickmortyApiClient {

    private final RestClient restClient;

    public RickmortyApiClient(RestClient rickMortyRestClient) {
        this.restClient = rickMortyRestClient;
    }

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

    @Cacheable(value = "charactersStatusByIds", key = "#ids")
    public List<CharacterStatusExternalDto> fetchCharactersStatusByIds(List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        // Si solo hay 1 residente, la API retorna un objeto JSON en lugar de un array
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
