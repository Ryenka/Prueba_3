package cl.ufro.isoft.rickmorty.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

public class RickmortyApiModels {

    // Modelos para Ubicaciones (Desafío 3)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record LocationExternalDto(
            Integer id,
            String name,
            String type,
            String dimension,
            List<String> residents
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CharacterStatusExternalDto(
            Integer id,
            String status
    ) {}
}
