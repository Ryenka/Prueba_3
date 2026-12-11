package cl.ufro.isoft.rickmorty.controller;

import cl.ufro.isoft.rickmorty.dto.LocationCensusResponse;
import cl.ufro.isoft.rickmorty.service.LocationCensusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/locations")
public class LocationCensusController {

    private final LocationCensusService locationCensusService;

    public LocationCensusController(LocationCensusService locationCensusService) {
        this.locationCensusService = locationCensusService;
    }

    @GetMapping("/{id}/census")
    public ResponseEntity<LocationCensusResponse> getLocationCensus(@PathVariable Integer id) {
        return ResponseEntity.ok(locationCensusService.getLocationCensus(id));
    }
}