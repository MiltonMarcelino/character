package fiap.com.br.Character.controller;

import fiap.com.br.Character.dto.CharacterRequest;
import fiap.com.br.Character.service.CharacterService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/characters")
public class CharacterController {

    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @PostMapping
    public ResponseEntity<String> createCharacter(
            @Valid @RequestBody CharacterRequest characterRequest) {

        String response = characterService.createCharacter(characterRequest);

        return ResponseEntity.ok(response);
    }
}