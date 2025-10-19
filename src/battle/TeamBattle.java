package battle;

import droids.Droid;
import util.BattleLogger;
import java.util.List;
import java.util.Random;

public class TeamBattle {
    private final List<Droid> team1;
    private final List<Droid> team2;
    private final BattleLogger logger;

    public TeamBattle(List<Droid> team1, List<Droid> team2, BattleLogger logger) {
        this.team1 = team1;
        this.team2 = team2;
        this.logger = logger;
    }

    public void start() {
        System.out.println("\nКОМАНДНИЙ БІЙ!");
        logger.log("КОМАНДНИЙ БІЙ РОЗПОЧАТО");

        Random rand = new Random();
        while (isAlive(team1) && isAlive(team2)) {
            Droid d1 = getRandomAlive(team1, rand);
            Droid d2 = getRandomAlive(team2, rand);

            d1.attack(d2);
            logger.log(d1.getName() + " атакує " + d2.getName() + ". HP: " + d2.getHealth());

            if (d2.isAlive()) {
                d2.attack(d1);
                logger.log(d2.getName() + " атакує " + d1.getName() + ". HP: " + d1.getHealth());
            }
        }

        String winner = isAlive(team1) ? "Команда 1" : "Команда 2";
        System.out.println("\nПеремогла " + winner + "!");
        logger.log("Перемогла " + winner);
    }

    private boolean isAlive(List<Droid> team) {
        return team.stream().anyMatch(Droid::isAlive);
    }

    private Droid getRandomAlive(List<Droid> team, Random rand) {
        Droid d;
        do {
            d = team.get(rand.nextInt(team.size()));
        } while (!d.isAlive());
        return d;
    }
}
