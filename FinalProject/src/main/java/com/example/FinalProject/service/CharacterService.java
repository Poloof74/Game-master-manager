package com.example.FinalProject.service;

import com.example.FinalProject.entity.Character;
import com.example.FinalProject.repository.CharacterRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class CharacterService {


    private final CharacterRepository characterRepository;
    public CharacterService(CharacterRepository characterRepository) {
        this.characterRepository = characterRepository;
    }

    public Character getById(Long id) {
        return characterRepository.findById(id).orElseThrow(() -> new RuntimeException("Character not found with id: " + id));
    }

    public Character findByName(String name) {
        return characterRepository.findByName(name);
    }
    public Character findByRole(String role) {
        return characterRepository.findByRole(role);
    }
    public Character findByWeapon(String weapon) {
        return characterRepository.findByWeapon(weapon);
    }
    public Character findByIdIn(List<Long> ids) {
        return characterRepository.findByIdIn(ids);
    }
    public Character addCharacter(Character character) {
        return characterRepository.save(character);

    }
    public Character deleteCharacter(Long id) {

        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Character not found with id: " + id));
        characterRepository.deleteById(id);
        return character;
    }
    public Character updateCharacterHealth(Long id, int healthChange) {

        Character character = characterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Character not found"));

        character.updateHealth(healthChange);
        return characterRepository.save(character);
    }
    public List<Character> getAllCharacters() {
        return characterRepository.findAll();
    }
}
