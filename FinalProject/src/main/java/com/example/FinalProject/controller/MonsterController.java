package com.example.FinalProject.controller;

import com.example.FinalProject.entity.Monster;
import com.example.FinalProject.service.MonsterService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/monsters")
public class MonsterController {

    private MonsterService monsterService;

    public MonsterController(MonsterService monsterService) {
        this.monsterService = monsterService;
    }


    @GetMapping("/random/by-habitat/{habitatId}")
    public Optional<Monster> getRandomMonsterByHabitat(@PathVariable Long habitatId) {
        return monsterService.getRandomMonsterByHabitat(habitatId);
    }


    @GetMapping("/all")
    public List<Monster> findAll() {
        return monsterService.findAll();
    }

    @GetMapping("/info/{id}")
    public Monster getMonsterInfo(@PathVariable Long id) {
        return monsterService.getById(id);
    }

    @GetMapping("/by-habitat/{habitatId}")
    public List<Monster> getMonstersByHabitat(@PathVariable Long habitatId) {
            return monsterService.findMonstersByHabitat(habitatId);
    }

    @PutMapping("/{monsterId}/health")
    public void updateMonsterHealth(@PathVariable Long monsterId, @RequestBody int newHealth) {
        monsterService.checkAndUpdateMonsterStatus(monsterId, newHealth);
    }


}
