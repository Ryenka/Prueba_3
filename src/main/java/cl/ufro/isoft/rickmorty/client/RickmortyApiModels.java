package cl.ufro.isoft.rickmorty.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

public class RickmortyApiModels {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CharacterExternalDto(
            Integer id,
            String name,
            String status,
            String species,
            String gender,
            LocationRef location,
            List<String> episode
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record LocationRef(
            String name,
            String url
    ) {}
}
