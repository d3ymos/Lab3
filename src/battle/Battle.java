package battle;

import droids.Droid;
import util.BattleLogger;
import arena.Arena;
import java.util.Random;

public class Battle {
    protected Droid a;
    protected Droid b;
    protected BattleLogger logger;
    protected Arena arena;
    protected Random rand = new Random();

    public Battle(Droid a, Droid b, BattleLogger logger, Arena arena) {
        this.a = a; this.b = b; this.logger = logger; this.arena = arena;
    }

    public void start() {
        System.out.println("=== Бій 1 на 1: " + a.getName() + " vs " + b.getName() + " на аренi: " + arena.getName() + " ===");
        logger.log("Бій 1v1: " + a.getName() + " vs " + b.getName() + " | Arena: " + arena.getName());

        Droid attacker = rand.nextBoolean() ? a : b;
        Droid defender = attacker == a ? b : a;
        while (a.isAlive() && b.isAlive()) {
// arena periodic effect
            if (arena.getPeriodicDamage() > 0) {
                a.takeDamage(arena.getPeriodicDamage());
                b.takeDamage(arena.getPeriodicDamage());
                System.out.println("Арена завдає " + arena.getPeriodicDamage() + " шкоди обом.");
            }

// attacker attacks
            attacker.attack(defender);
            logger.log(attacker.getName() + " атакує " + defender.getName() + " HP: " + defender.getHealth());
            if (!defender.isAlive()) break;

// swap
            Droid t = attacker; attacker = defender; defender = t;
        }
        Droid winner = a.isAlive() ? a : b;
        System.out.println("Переможець: " + winner.getName());
        logger.log("Переможець: " + winner.getName());
    }
}