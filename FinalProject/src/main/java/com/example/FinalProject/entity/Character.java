package com.example.FinalProject.entity;

import jakarta.persistence.*;
import com.example.FinalProject.enums.Status;


@Entity
@Table(name = "characters")
public class Character {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String role;
    private String weapon;
    private int health;
    private int damage;
    @Enumerated(EnumType.STRING)
    private Status status;

    protected Character(){}
    public Character(Long id, String name, String role, String weapon, int health, int damage, Status status) {

        this.id = id;
        this.name = name;
        this.role = role;
        this.weapon = weapon;
        this.health = health;
        this.damage = damage;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String getWeapon() {
        return weapon;
    }
    public void setWeapon(String weapon) {
        this.weapon = weapon;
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
    public Status getStatus() {
        return status;
    }
    public void setStatus(Status status) {
        this.status = status;
    }
    public void updateHealth(int healthChange) {
        this.health += healthChange;
        if (this.health <= 0) {
            this.status = Status.DEAD;
        } else {
            this.status = Status.ALIVE;
        }
    }



}

