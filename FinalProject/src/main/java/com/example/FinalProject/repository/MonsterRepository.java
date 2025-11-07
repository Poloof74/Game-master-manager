package com.example.FinalProject.repository;

import com.example.FinalProject.entity.Monster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
@Repository
public interface MonsterRepository extends JpaRepository<Monster, Long> {

    @Query(value = "SELECT * FROM Monster WHERE habitat_id = :habitatId ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Monster findRandomMonsterByHabitat(@Param("habitatId") Long habitatId);

    List<Monster> findAll();
    List<Monster> findByName(String name);
    List<Monster> findByHabitat_Id(Long habitatId);
    List<Monster> findByIdIn(List<Long> ids);
    Monster getById(Long id);
}
