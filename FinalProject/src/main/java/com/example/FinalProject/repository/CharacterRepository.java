package com.example.FinalProject.repository;

import org.springframework.stereotype.Repository;
import com.example.FinalProject.entity.Character;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
    public interface CharacterRepository extends JpaRepository<Character, Long> {
    List<Character> findAll();
    Character findByName(String name);
    Character findByRole(String role);
    Character findByWeapon(String weapon);
    Character findByIdIn(List<Long> ids);
    Character getById(Long id);

    }

