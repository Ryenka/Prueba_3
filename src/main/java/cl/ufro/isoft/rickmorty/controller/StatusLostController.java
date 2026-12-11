package cl.ufro.isoft.rickmorty.controller;

import cl.ufro.isoft.rickmorty.dto.LostCharacterResponse;
import cl.ufro.isoft.rickmorty.service.LostCharacterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/characters")
public class StatusLostController {

    private final LostCharacterService lostCharacterService;

    public StatusLostController(LostCharacterService lostCharacterService) {
        this.lostCharacterService = lostCharacterService;
    }

    @GetMapping("/lost")
    public ResponseEntity<List<LostCharacterResponse>> getLostCharacters() {
        return ResponseEntity.ok(lostCharacterService.getLostCharacters());
    }
}