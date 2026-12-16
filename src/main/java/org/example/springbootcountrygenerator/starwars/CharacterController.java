package org.example.springbootcountrygenerator.starwars;

import org.example.springbootcountrygenerator.starwars.enums.TestEnum;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/starwars")
public class CharacterController {

    private final CharacterService characterService;

    @Autowired
    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @GetMapping("/allCharacters")
    public Iterable findAllCharacters() {
        return characterService.findAllCharacters();
    }


    @GetMapping("/character")
    public ResponseEntity<CharacterDTO> retrieveRandomPerson() {
        return ResponseEntity.ok(characterService.getPerson());
    }
    @GetMapping("character/find")
    public ResponseEntity<CharacterDTO> findById(){
        return ResponseEntity.ok(characterService.getPerson());
    }

    @PostMapping("/character/save")
    public ResponseEntity<CharacterDTO> saveRandomPerson() {
        return ResponseEntity.ok(characterService.saveCharacter(characterService.getPerson()));
    }



    @PostMapping("/character/delete/{name}")
    public void deletebyName(@PathVariable String name) {
        ResponseEntity.ok(TestEnum.INVALID_USER_ID);
        characterService.deleteCharacter(name);
    }
}
