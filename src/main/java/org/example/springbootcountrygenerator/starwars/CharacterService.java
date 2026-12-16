package org.example.springbootcountrygenerator.starwars;

import org.example.springbootcountrygenerator.starwars.entity.Character;
import org.example.springbootcountrygenerator.starwars.repository.CharacterRepository;
import org.example.springbootcountrygenerator.starwars.response.ApiCharacterResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;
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

    public CharacterDTO saveCharacter(CharacterDTO characterDTO) {
        Character character = new Character(characterDTO.getEyeColor(), characterDTO.getBirthYear(), characterDTO.getName());
        Character savedCharacter = characterRepository.save(character);
        CharacterDTO newSavedCharacter = new CharacterDTO(savedCharacter.getName(), savedCharacter.getEyeColor(), savedCharacter.getBirthDate());
        return newSavedCharacter ;
    }


    public Iterable<Character> findAllCharacters() {
        return characterRepository.findAll();
    }

    public String findById(Character character){
        characterRepository.findById(character.getId());
        return "Character has been located by listed ID";
    }

//  public Optional<Character> findById(UUID uuid){
//        Character foundCharacter = null;
//      if  (Optional<Character> foundCharacter = characterRepository.findById(uuid));
//      return Optional.ofNullable(foundCharacter);
//  }

//    public CharacterDTO findByName(Character character){
//        characterRepository.findByName(character.getName());
//        return CharacterDTO;
//    }
//    public CharacterDTO findCharacterByName(String characterName){
//       characterRepository.findByName(characterName);
//        return CharacterDTO;
//    }

    public void deleteCharacter(String NametoDelete) {
        characterRepository.deleteCharacterByName(NametoDelete);
    }

}

