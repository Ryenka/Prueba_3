package cl.ufro.isoft.rickmorty.service;

import cl.ufro.isoft.rickmorty.client.RickmortyApiClient;
import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.CharacterStatusExternalDto;
import cl.ufro.isoft.rickmorty.client.RickmortyApiModels.LocationExternalDto;
import cl.ufro.isoft.rickmorty.dto.LocationCensusResponse;
import cl.ufro.isoft.rickmorty.dto.ResidentStatusSummary;
import cl.ufro.isoft.rickmorty.exception.LocationNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class LocationCensusService {

    private final RickmortyApiClient apiClient;

    public LocationCensusService(RickmortyApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public LocationCensusResponse getLocationCensus(Integer locationId) {
        LocationExternalDto location = apiClient.fetchLocationById(locationId);
        if (location == null) {
            throw new LocationNotFoundException(locationId);
        }

        List<String> residentUrls = location.residents() != null
                ? location.residents()
                : Collections.emptyList();

        List<Integer> residentIds = residentUrls.stream()
                .map(this::extractIdFromUrl)
                .toList();

        List<CharacterStatusExternalDto> residents = apiClient.fetchCharactersStatusByIds(residentIds);

        long aliveCount = 0;
        long deadCount = 0;
        long unknownCount = 0;

        for (CharacterStatusExternalDto resident : residents) {
            if ("Alive".equalsIgnoreCase(resident.status())) {
                aliveCount++;
            } else if ("Dead".equalsIgnoreCase(resident.status())) {
                deadCount++;
            } else {
                unknownCount++;
            }
        }

        ResidentStatusSummary statusSummary = new ResidentStatusSummary(aliveCount, deadCount, unknownCount);

        return new LocationCensusResponse(
                location.id(),
                location.name(),
                location.type(),
                location.dimension(),
                residentUrls.size(),
                statusSummary
        );
    }

    private Integer extractIdFromUrl(String url) {
        int lastSlashIndex = url.lastIndexOf('/');
        return Integer.parseInt(url.substring(lastSlashIndex + 1));
    }
}