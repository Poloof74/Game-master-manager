package com.example.FinalProject.controller;




import com.example.FinalProject.entity.Character;
import com.example.FinalProject.repository.CharacterRepository;
import com.example.FinalProject.service.CharacterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/adventure")
public class CharacterController {

    private final CharacterService characterService;


    public CharacterController(CharacterService characterService, CharacterRepository characterRepository) {
        this.characterService = characterService;
    }

    @GetMapping("character/start")
    public String startAdventure() {
        return "Welcome to the Adventure Game! Choose your path:\n" +
                "1 - Warrior\n" +
                "2 - Mage\n" +
                "3 - Rogue\n" +
                "4 - Healer\n" +
                "5 - Archery\n" +
                "To choose a path, use the endpoint /adventure/character/{id}, replacing {id} with your choice number.";
    }

    @GetMapping("/character/{ids}")
    public String choosePath(@PathVariable String ids) {

        String[] chosenPath = ids.split("-");

        return switch (chosenPath[0]) {
            case "1" -> "You chose the Warrior path! Prepare for battle!\n"+
            "To Display character info, use the endpoint /adventure/character/info/1.";
            case "2" -> "You chose the Mage path! Master the arcane arts!\n"+
            "To Display character info, use the endpoint /adventure/character/info/2.";
            case "3" -> "You chose the Rogue path! Stealth and cunning are your allies!\n"+
            "To Display character info, use the endpoint /adventure/character/info/3.";
            case "4" -> "You chose the Healer path! Compassion and support lead the way!\n"+
            "To Display character info, use the endpoint /adventure/character/info/4.";
            case "5" -> "You chose the Archery path! Precision and agility guide you!\n"+
                    "To Display character info, use the endpoint /adventure/character/info/5.";
            default -> "Invalid choice! Please select a valid path.";
        };
    }

    @GetMapping("/character/info/{id}")
    public Character getCharacterInfo(@PathVariable Long id) {
        return characterService.getById(id);
    }


    @GetMapping("/character/all")
    public List<Character> getAllCharacters() {
        return characterService.getAllCharacters();
    }


    @PostMapping("/character")
    public Character addCharacter(@RequestBody Character character) {

        return characterService.addCharacter(character);
    }

    @DeleteMapping("/{id}")
    public Character deleteCharacter(@PathVariable Long id) {

        return characterService.deleteCharacter(id);
    }

    @PutMapping("/{id}/health")
    public Character updateHealth(@PathVariable Long id, @RequestBody int healthChange) {
        return characterService.updateCharacterHealth(id, healthChange);
    }

}

