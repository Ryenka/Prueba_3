package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LostCharacterResponse(
        Integer id,
        String nombre,
        String genero,
        @JsonProperty("ubicacion_actual") String ubicacionActual,
        Integer episodios
) {}
