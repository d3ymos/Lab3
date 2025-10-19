package main;

import battle.Battle;
import battle.TeamBattle;
import droids.*;
import util.BattleLogger;

import java.util.*;

public class Main {
    private static final List<Droid> droids = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);
    private static final BattleLogger logger = new BattleLogger();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("""
                    
                    === МЕНЮ ===
                    1. Створити дроїда
                    2. Показати список дроїдів
                    3. Бій 1 на 1
                    4. Командний бій
                    5. Записати бій у файл
                    6. Відтворити бій з файлу
                    0. Вихід
                    """);
            System.out.print("Виберіть пункт: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createDroid();
                case 2 -> showDroids();
                case 3 -> startSingleBattle();
                case 4 -> startTeamBattle();
                case 5 -> logger.saveToFile();
                case 6 -> logger.replayFromFile();
            }
        } while (choice != 0);
    }

    private static void createDroid() {
        System.out.println("""
                Виберіть тип дроїда:
                1. Attack Droid
                2. Defender Droid
                3. Healer Droid
                """);
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Введіть ім'я дроїда: ");
        String name = sc.nextLine();

        Droid droid = switch (type) {
            case 1 -> new AttackDroid(name);
            case 2 -> new DefenderDroid(name);
            case 3 -> new HealerDroid(name);
            default -> null;
        };

        if (droid != null) {
            droids.add(droid);
            System.out.println("✅ Створено: " + droid);
        }
    }

    private static void showDroids() {
        if (droids.isEmpty()) {
            System.out.println("Список порожній!");
            return;
        }
        System.out.println("=== Список дроїдів ===");
        for (int i = 0; i < droids.size(); i++) {
            System.out.println((i + 1) + ". " + droids.get(i));
        }
    }

    private static void startSingleBattle() {
        if (droids.size() < 2) {
            System.out.println("Створіть хоча б 2 дроїди!");
            return;
        }

        showDroids();
        System.out.print("Виберіть першого дроїда: ");
        int i1 = sc.nextInt() - 1;
        System.out.print("Виберіть другого дроїда: ");
        int i2 = sc.nextInt() - 1;

        new Battle(droids.get(i1), droids.get(i2), logger).start();
    }

    private static void startTeamBattle() {
        if (droids.size() < 4) {
            System.out.println("Створіть хоча б 4 дроїди!");
            return;
        }

        List<Droid> team1 = droids.subList(0, droids.size() / 2);
        List<Droid> team2 = droids.subList(droids.size() / 2, droids.size());
        new TeamBattle(team1, team2, logger).start();
    }
}
