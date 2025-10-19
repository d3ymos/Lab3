package battle;

import droids.Droid;
import util.BattleLogger;
import java.util.Random;

public class Battle {
    private final Droid d1;
    private final Droid d2;
    private final BattleLogger logger;

    public Battle(Droid d1, Droid d2, BattleLogger logger) {
        this.d1 = d1;
        this.d2 = d2;
        this.logger = logger;
    }

    public void start() {
        System.out.println("\nБІЙ 1 НА 1: " + d1.getName() + " VS " + d2.getName());
        logger.log("БІЙ: " + d1.getName() + " VS " + d2.getName());

        Random rand = new Random();
        Droid attacker = rand.nextBoolean() ? d1 : d2;
        Droid defender = attacker == d1 ? d2 : d1;

        while (d1.isAlive() && d2.isAlive()) {
            attacker.attack(defender);
            logger.log(attacker.getName() + " атакує " + defender.getName() + ". HP: " + defender.getHealth());
            if (!defender.isAlive()) break;

            // міняємось ролями
            Droid temp = attacker;
            attacker = defender;
            defender = temp;
        }

        Droid winner = d1.isAlive() ? d1 : d2;
        System.out.println("\nПереможець: " + winner.getName() + "!");
        logger.log("Переможець: " + winner.getName());
    }
}
