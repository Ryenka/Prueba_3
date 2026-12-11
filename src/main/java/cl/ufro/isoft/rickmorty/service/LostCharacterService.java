package cl.ufro.isoft.rickmorty.service;

import cl.ufro.isoft.rickmorty.client.RickmortyApiClient;
import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.CharacterExternalDto;
import cl.ufro.isoft.rickmorty.dto.LostCharacterResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LostCharacterService {

    private final RickmortyApiClient apiClient;

    public LostCharacterService(RickmortyApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<LostCharacterResponse> getLostCharacters() {
        return apiClient.fetchCharacters1To100().stream()
                .filter(this::isLostAlien)
                .map(this::toResponse)
                .toList();
    }

    private boolean isLostAlien(CharacterExternalDto character) {
        return "unknown".equalsIgnoreCase(character.status())
                && "Alien".equalsIgnoreCase(character.species());
    }

    private LostCharacterResponse toResponse(CharacterExternalDto character) {
        String currentLocation = (character.location() != null && character.location().name() != null)
                ? character.location().name()
                : "unknown";

        int episodeCount = (character.episode() != null)
                ? character.episode().size()
                : 0;

        return new LostCharacterResponse(
                character.id(),
                character.name(),
                character.gender(),
                currentLocation,
                episodeCount
        );
    }
}