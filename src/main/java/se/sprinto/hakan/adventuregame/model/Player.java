package se.sprinto.hakan.adventuregame.model;

public class Player extends Creature {
    private boolean foundKey = false;

    public Player(int damage, int health, String name, int intelligence) {
        super(damage, health, name, intelligence);
    }

    public boolean foundKey() {
        return foundKey;
    }

    public void setFoundKey(boolean foundKey) {
        this.foundKey = foundKey;
    }
}
