package battle;

import droids.Droid;
import util.BattleLogger;
import arena.Arena;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TeamBattle {
    private final List<Droid> team1;
    private final List<Droid> team2;
    private final BattleLogger logger;
    private final Arena arena;
    private final Strategy strat1;
    private final Strategy strat2;
    private final Random rand = new Random();


    public TeamBattle(List<Droid> t1, List<Droid> t2, BattleLogger logger, Arena arena, Strategy s1, Strategy s2) {
        this.team1 = new ArrayList<>(t1);
        this.team2 = new ArrayList<>(t2);
        this.logger = logger;
        this.arena = arena;
        this.strat1 = s1; this.strat2 = s2;
    }


    private boolean anyAlive(List<Droid> team) {
        return team.stream().anyMatch(Droid::isAlive);
    }


    private Droid pickTarget(List<Droid> enemies, Strategy s) {
        List<Droid> alive = new ArrayList<>();
        for (Droid d : enemies) if (d.isAlive()) alive.add(d);
        if (alive.isEmpty()) return null;
        return switch (s) {
            case RANDOM -> alive.get(rand.nextInt(alive.size()));
            case LOWEST_HP -> alive.stream().min((x,y) -> Integer.compare(x.getHealth(), y.getHealth())).get();
            case HIGHEST_DAMAGE -> alive.stream()
                    .max((x, y) -> Integer.compare(x.getDamage(), y.getDamage()))
                    .get();
            case ROUND_ROBIN -> alive.get(rand.nextInt(alive.size()));
        };
    }


    public void start() {
        System.out.println("=== Командний бій на аренi: " + arena.getName() + " ===");
        logger.log("Командний бій | Arena: " + arena.getName());
        int round = 1;
        while (anyAlive(team1) && anyAlive(team2)) {
            System.out.println("-- Раунд " + round + " --");
// arena effect
            if (arena.getPeriodicDamage() > 0) {
                team1.forEach(d -> { if (d.isAlive()) d.takeDamage(arena.getPeriodicDamage()); });
                team2.forEach(d -> { if (d.isAlive()) d.takeDamage(arena.getPeriodicDamage()); });
            }
// each side performs action (team1 then team2)
            for (Droid d : team1) {
                if (!d.isAlive()) continue;
                Droid target = pickTarget(team2, strat1);
                if (target == null) break;
                d.attack(target);
                logger.log(d.getName() + " атакує " + target.getName() + " HP: " + target.getHealth());
            }
            for (Droid d : team2) {
                if (!d.isAlive()) continue;
                Droid target = pickTarget(team1, strat2);
                if (target == null) break;
                d.attack(target);
                logger.log(d.getName() + " атакує " + target.getName() + " HP: " + target.getHealth());
            }
            round++;
        }
        String winner = anyAlive(team1) ? "Команда 1" : "Команда 2";
        System.out.println("Перемогла: " + winner);
        logger.log("Перемогла: " + winner);
    }
}