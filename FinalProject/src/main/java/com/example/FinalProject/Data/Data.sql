CREATE DATABASE Adventure;
USE Adventure;

    CREATE TABLE characters (
        id INT AUTO_INCREMENT PRIMARY KEY,
        name VARCHAR(10) NOT NULL,
        role VARCHAR(10) NOT NULL,
        weapon VARCHAR(50) NOT NULL,
        health INT NOT NULL,
        damage INT NOT NULL,
        status VARCHAR(20) NOT NULL
    );


    INSERT INTO characters (id, name, role, weapon, health, damage, status) VALUES
    (1, 'Thorin', 'Warrior', 'Axe', 20, 8, 'ALIVE'),
    (2, 'Elara', 'Mage', 'Staff', 15, 6, 'ALIVE'),
    (3, 'Drogon', 'Rogue', 'Dagger', 10, 5, 'ALIVE'),
    (4, 'Gorath', 'Paladin', 'Sword', 20, 4, 'ALIVE'),
    (5, 'Liora', 'Archer', 'Bow', 15, 4, 'ALIVE');
SELECT * FROM characters;
SELECT * FROM characters WHERE id = 3;
DROP TABLE characters;


CREATE TABLE Habitat (
                          id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(255) NOT NULL
);

INSERT INTO Habitat (id, name) VALUES
(1,'Caves'),
(2,'Forests'),
(3,'Mountains'),
(4,'Volcanoes'),
(5,'Castles');


CREATE TABLE Monster (
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    habitat_id INT UNSIGNED,
    damage INT NOT NULL,
    health INT NOT NULL,
    status VARCHAR(50) NOT NULL,
    FOREIGN KEY (habitat_id) REFERENCES Habitat(id)
);

INSERT INTO Monster (id, name, habitat_id, damage, health, status) VALUES
(1, 'Goblin', 1, 3, 10, 'Alive'),
(2, 'Orc', 2, 7, 20, 'Alive'),
(3, 'Troll', 3, 5, 15, 'Alive'),
(4, 'Dragon', 4, 9, 25, 'Alive'),
(5, 'Vampire', 5, 5, 9, 'Alive'),
(6, 'Zombie', 5, 5, 7, 'Alive'),
(7, 'Giant Spider', 2, 5, 8, 'Alive'),
(8, 'Fire Elemental', 4, 6, 12, 'Alive'),
(9, 'Ice Golem', 3, 7, 15, 'Alive'),
(10, 'Dark Elf', 2, 5, 10, 'Alive'),
(11, 'Hydra', 4, 8, 20, 'Alive'),
(12, 'Wraith', 5, 6, 10, 'Alive'),
(13, 'Bat', 1, 2, 3, 'Alive'),
(14, 'Skeleton', 1, 5, 6, 'Alive');


