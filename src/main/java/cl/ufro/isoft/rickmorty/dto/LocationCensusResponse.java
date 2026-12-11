package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LocationCensusResponse(
        Integer id,
        String nombre,
        String tipo,
        String dimension,
        @JsonProperty("total_residentes") Integer totalResidentes,
        @JsonProperty("estado_residentes") ResidentStatusSummary estadoResidentes
) {}