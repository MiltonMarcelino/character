package fiap.com.br.Character.service;

import fiap.com.br.Character.dto.CharacterRequest;
import fiap.com.br.Character.entity.Character;
import fiap.com.br.Character.repository.CharacterRepository;
import org.springframework.stereotype.Service;

@Service
public class CharacterService {

    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }

    public String createCharacter(CharacterRequest request) {

        Character character = new Character();

        character.setName(request.name());
        character.setEmail(request.email());
        character.setAge(request.age());
        character.setCharacterClass(request.characterClass());
        character.setLevel(request.level());
        character.setHp(request.hp());
        character.setCreatedAt(request.createdAt());
        character.setCharacterCode(request.characterCode());

        repository.save(character);

        return "Personagem salvo no banco com sucesso!";
    }
}