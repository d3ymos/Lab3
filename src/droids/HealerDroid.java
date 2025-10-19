package droids;

public class HealerDroid extends Droid {
    public HealerDroid(String name) {
        super(name, 90, 15);
    }

    @Override
    public void attack(Droid enemy) {
        heal();
    }

    public void heal() {
        int healAmount = 20;
        health += healAmount;
        if (health > 100) health = 100;
        System.out.println(name + " лікує себе на " + healAmount + " HP!");
    }
}
