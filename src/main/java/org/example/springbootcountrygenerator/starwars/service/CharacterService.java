package org.example.springbootcountrygenerator.starwars.service;

import org.example.springbootcountrygenerator.starwars.dtos.CharacterDTO;
import org.example.springbootcountrygenerator.starwars.entity.Character;
import org.example.springbootcountrygenerator.starwars.repository.CharacterRepository;
import org.example.springbootcountrygenerator.starwars.response.ApiCharacterResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Random;
import java.util.UUID;

@Service
public class CharacterService {

    private static final String SW_URL = "https://www.swapi.tech/api/people/";
    private final RestTemplate restTemplate;
    private final CharacterRepository characterRepository;

    @Autowired
    public CharacterService(RestTemplate restTemplate, CharacterRepository characterRepository) {
        this.restTemplate = restTemplate;
        this.characterRepository = characterRepository;
    }

    public CharacterDTO getPerson() {
        ApiCharacterResponse response = restTemplate.getForObject(SW_URL + randomNumber(), ApiCharacterResponse.class);
        return response.getResult().getProperties();
    }

    public int randomNumber() {
        Random random = new Random();
        int randomint = random.nextInt(82) + 1;
        return randomint;
    }

    public Character saveCharacter(CharacterDTO characterDTO) {
        Character character = new Character(characterDTO.getEyeColor(), characterDTO.getBirthYear(), characterDTO.getName());
        Character savedCharacter = characterRepository.save(character);
        //CharacterDTO newSavedCharacter = new CharacterDTO(savedCharacter.getName(), savedCharacter.getEyeColor(), savedCharacter.getBirthDate());
        return savedCharacter ;
    }


    public Iterable<Character> findAllCharacters() {
        return characterRepository.findAll();
    }

    public Character findCharacterById(UUID uuid){
       return characterRepository.findById(uuid).get();
    }

    public Character findCharacterByName(String name){
        return characterRepository.findCharacterByName(name);
    }


    public CharacterDTO deleteCharacterById(UUID uuid){
      Character characterToDelete =  characterRepository.findCharacterById(uuid);
        CharacterDTO DeletedAsDTO = new CharacterDTO(characterToDelete.getName(), characterToDelete.getEyeColor(), characterToDelete.getBirthDate());
        characterRepository.deleteById(uuid);
        return DeletedAsDTO;
    }

    public CharacterDTO deleteCharacterByName(String name){
        Character characterToDelete =  characterRepository.findCharacterByName(name);
        CharacterDTO DeletedAsDTO = new CharacterDTO(characterToDelete.getName(), characterToDelete.getEyeColor(), characterToDelete.getBirthDate());
        characterRepository.deleteCharacterByName(name);
        return DeletedAsDTO;
    }

    public void deleteCharacter(String NametoDelete) {
        characterRepository.deleteCharacterByName(NametoDelete);
    }


}


