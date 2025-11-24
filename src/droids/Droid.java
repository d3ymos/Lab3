package droids;

import weapons.Weapon;
import util.AnsiColor;
import java.util.Random;


public abstract class Droid {
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int damage;
    protected int energy;
    protected int maxEnergy;
    protected int accuracy; // 0-100
    protected Weapon weapon;
    protected Random rand = new Random();


    public Droid(String name, int health, int damage, int energy, int accuracy) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
        this.energy = energy;
        this.maxEnergy = energy;
        this.accuracy = accuracy;
    }

    public boolean isAlive() { return health > 0; }

    public String shortStr() {
        return String.format("%s %sHP:%d/%d E:%d/%d D:%d A:%d",
                AnsiColor.BOLD + name + AnsiColor.RESET,
                "|", health, maxHealth, energy, maxEnergy, damage, accuracy);
    }

public void equip(Weapon w) { this.weapon = w; }

protected boolean rollHit(int modifier) {
    int roll = rand.nextInt(100) + 1;
    return roll <= Math.max(0, accuracy + modifier);
}

public void attack(Droid target) {
    if (!isAlive() || !target.isAlive()) return;
    if (energy <= 0) {
        System.out.println(name + " занадто втомлений щоб атакувати.");
        return;
    }
    int energyCost = 5;
    energy = Math.max(0, energy - energyCost);

    int accMod = weapon == null ? 0 : weapon.getAccuracyModifier();
    boolean hit = rollHit(accMod);
    if (!hit) {
        System.out.println(name + " промахується по " + target.name + "!");
        return;
    }

    int base = weapon == null ? damage : weapon.getDamage();
    int dealt = rand.nextInt(base/2 + 1, base + 1);
// critical
    if (rand.nextInt(100) < (weapon == null ? 5 : weapon.getCritChance())) {
        dealt *= 2;
        System.out.println(AnsiColor.YELLOW + "КРИТИЧНИЙ УДАР!" + AnsiColor.RESET);
    }
    target.takeDamage(dealt);
    System.out.println(name + " атакує " + target.name + " на " + dealt + " шкоди.");

// weapon special
    if (weapon != null) weapon.onHit(target);

// passive regenerate chance
    regeneratePassive();
}

public void takeDamage(int d) {
    health -= d;
    if (health < 0) health = 0;
}

public void regeneratePassive() {
    if (rand.nextInt(100) < 25) { // 25% chance
        int regen = rand.nextInt(5, 16);
        health = Math.min(maxHealth, health + regen);
        System.out.println(name + " регенерує " + regen + " HP. (" + health + "/" + maxHealth + ")");
    }
// small energy regain
    if (rand.nextInt(100) < 50) {
        int er = rand.nextInt(3, 8);
        energy = Math.min(maxEnergy, energy + er);
    }
}

public void activeHeal(int amount) {
    health = Math.min(maxHealth, health + amount);
    System.out.println(name + " відновлює " + amount + " HP.");
}

public String getName() { return name; }
public int getHealth() { return health; }
public int getEnergy() { return energy; }
public int getDamage() { return damage; }
}