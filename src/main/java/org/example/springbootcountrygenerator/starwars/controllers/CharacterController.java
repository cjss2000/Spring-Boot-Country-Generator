package org.example.springbootcountrygenerator.starwars.controllers;

import org.example.springbootcountrygenerator.starwars.dtos.CharacterDTO;
import org.example.springbootcountrygenerator.starwars.service.CharacterService;
import org.example.springbootcountrygenerator.starwars.entity.Character;
import org.example.springbootcountrygenerator.starwars.enums.ErrorMessages;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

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
    @GetMapping("character/find/id/{id}")
    public ResponseEntity<CharacterDTO> hi(@PathVariable("id") UUID uuid){
        CharacterDTO characterDTO = new CharacterDTO();
        Character newCharacter = characterService.findCharacterById(uuid);
        characterDTO.setName(newCharacter.getName());
        characterDTO.setEyeColor(newCharacter.getEyeColor());
        characterDTO.setBirthYear(newCharacter.getBirthDate());

        return ResponseEntity.ok(characterDTO);
    }
    @GetMapping("character/find/name/{name}")
    public ResponseEntity<CharacterDTO> findName(@PathVariable String name){
        CharacterDTO characterDTO = new CharacterDTO();
        Character newCharacter = characterService.findCharacterByName(name);
        characterDTO.setName(newCharacter.getName());
        characterDTO.setEyeColor(newCharacter.getEyeColor());
        characterDTO.setBirthYear(newCharacter.getBirthDate());
        return  ResponseEntity.ok(characterDTO);
    }

    @PostMapping("/character/save")
    public ResponseEntity<Character> saveRandomPerson() {
        return ResponseEntity.ok(characterService.saveCharacter(characterService.getPerson()));
    }



    @PostMapping("/character/delete/name/{name}")
    public ResponseEntity<ErrorMessages> deleteCharacterByName(@PathVariable String name) {
        Character newCharacter = characterService.findCharacterByName(name);
        if (newCharacter == null) {
            return ResponseEntity.ok(ErrorMessages.INVALID_USER_NAME);
        } else {
            characterService.deleteCharacterByName(name);
            return ResponseEntity.ok(ErrorMessages.VALID_USER_NAME);

        }
    }

    @PostMapping("/character/delete/id/{id}")
    public ResponseEntity<CharacterDTO> deleteById(@PathVariable UUID uuid){
        return  ResponseEntity.ok(characterService.deleteCharacterById(uuid));
    }

}
