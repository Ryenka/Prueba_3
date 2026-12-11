package cl.ufro.isoft.rickmorty.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ResidentStatusSummary(
        @JsonProperty("Alive") long alive,
        @JsonProperty("Dead") long dead,
        @JsonProperty("unknown") long unknown
) {}