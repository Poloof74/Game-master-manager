package com.example.FinalProject.entity;

import jakarta.persistence.*;


@Entity
public class Monster {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int health;
    private int damage;
    private  String status;

    @ManyToOne
//    @JoinColumn(name = "habitat_id", nullable = false)
    private Habitat habitat;

    @Entity
    public class Habitat {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String name;


        public Long getId() {
            return id;
        }
        public void setId(Long id) {
            this.id = id;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }

    protected Monster(){}
    public Monster( String name, String type, String habitat, int health, int damage, String status) {

        this.name = name;
        this.health = health;
        this.damage = damage;
        this.status = status;
    }

    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }
    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

}