package com.example.FinalProject.service;

import com.example.FinalProject.entity.Monster;
import com.example.FinalProject.repository.MonsterRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MonsterService {

    public final MonsterRepository monsterRepository;
    public MonsterService(MonsterRepository monsterRepository) {
        this.monsterRepository = monsterRepository;
    }
    public List<Monster> findAll() {
        return monsterRepository.findAll();
    }
    public List<Monster> findByName(String name) {
        return monsterRepository.findByName(name);
    }
    public List<Monster> findMonstersByHabitat(Long habitatId) {
        return monsterRepository.findByHabitat_Id(habitatId);
    }
    public List<Monster> findByIdIn(List<Long> ids) {
        return monsterRepository.findByIdIn(ids);
    }
        public Monster getById(Long id){
            return monsterRepository.findById(id).orElseThrow(() -> new RuntimeException("Monster not found with id: " + id));
        }

    public List<Monster> addMonster(Monster monster) {
        monsterRepository.save(monster);
        return monsterRepository.findAll();
    }
    public List<Monster> deleteCharacter(Long id) {
        monsterRepository.deleteById(id);
        return monsterRepository.findAll();
    }

    public Optional<Monster> getRandomMonsterByHabitat(Long habitatId) {
        Monster monster = monsterRepository.findRandomMonsterByHabitat(habitatId);
        return monster != null ? Optional.of(monster) : Optional.empty();
    }

    public void checkAndUpdateMonsterStatus(Long monsterId, int newHealth) {
        Optional<Monster> optionalMonster = monsterRepository.findById(monsterId);
        if (optionalMonster.isPresent()) {
            Monster monster = optionalMonster.get();
            monster.setHealth(newHealth);
            if (newHealth <= 0) {
                monster.setStatus("defeated");

            } else {
                throw new EntityNotFoundException("Monster not found with id: " + monsterId);
            }

        }
    }
}

