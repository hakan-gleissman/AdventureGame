package se.sprinto.hakan.adventuregame.model;

import java.util.Objects;

public abstract class Creature {
    private int damage;
    private int health;

    private String name;

    private int intelligence;

    public Creature(int damage, int health, String name, int intelligence) {
        this.damage = damage;
        this.health = health;
        this.name = name;
        this.intelligence = intelligence;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public int getHealth() {
        return health;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public void takeDamage(int damage) {

        this.health = this.health - damage;
    }

    public boolean isAlive() {
        if (health > 0) {
            return true;
        }
        return false;
        //return this.health > 0;
    }

    public void attack(Creature creature) {

        creature.takeDamage(this.damage);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Creature creature = (Creature) o;
        return damage == creature.damage && health == creature.health && intelligence == creature.intelligence && Objects.equals(name, creature.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(damage, health, name, intelligence);
    }
}
