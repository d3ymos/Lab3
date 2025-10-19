package droids;

import java.util.Random;

public abstract class Droid {
    protected String name;
    protected int health;
    protected int damage;

    public Droid(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
    }

    public void attack(Droid enemy) {
        Random rand = new Random();
        int dealt = rand.nextInt(damage / 2, damage + 1);
        enemy.takeDamage(dealt);
        System.out.println(name + " атакує " + enemy.getName() + " на " + dealt + " урону!");
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public String toString() {
        return name + " [HP=" + health + ", DMG=" + damage + "]";
    }
}
