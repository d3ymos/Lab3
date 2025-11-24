package droids;

public class HealerDroid extends Droid {
    public HealerDroid(String name) {
        super(name, 90, 10, 80, 70);
    }

    // healer can heal ally instead of attacking
    public void healAlly(Droid ally) {
        if (energy < 10) {
            System.out.println(name + " замало енергії щоб лікувати.");
            return;
        }
        energy -= 10;
        int amount = 20;
        ally.activeHeal(amount);
        System.out.println(name + " лікує " + ally.getName() + " на " + amount + " HP.");
    }

    @Override
    public void attack(Droid target) {
// default healer prefers to heal self if low
        if (this.health < this.maxHealth * 0.5 && energy >= 8) {
            int am = 18;
            energy -= 8;
            this.activeHeal(am);
            return;
        }
        super.attack(target);
    }
}