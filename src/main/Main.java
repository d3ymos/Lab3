package main;

import droids.*;
import weapons.*;
import battle.*;
import util.BattleLogger;
import arena.Arenas;
import arena.Arena;

import java.util.*;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final List<Droid> pool = new ArrayList<>();
    private static final BattleLogger logger = new BattleLogger();

    public static void main(String[] args) {
        preload();
        int choice;
        do {
            menu();
            choice = readInt();
            switch (choice) {
                case 1 -> createDroid();
                case 2 -> listDroids();
                case 3 -> oneOnOne();
                case 4 -> teamBattle();
                case 5 -> logger.save();
                case 6 -> logger.replay();
                case 0 -> System.out.println("Вихід...");
                default -> System.out.println("Невірний вибір");
            }
        } while (choice != 0);
    }

private static void preload() {
    AttackDroid a = new AttackDroid("Ares"); a.equip(new LaserGun()); pool.add(a);
    DefenderDroid d = new DefenderDroid("Tank"); d.equip(new RocketLauncher()); pool.add(d);
    HealerDroid h = new HealerDroid("Mercy"); h.equip(new ShockBlaster()); pool.add(h);
    SniperDroid s = new SniperDroid("Hawk"); s.equip(new LaserGun()); pool.add(s);
}

private static void menu() {
    System.out.println("\n=== МЕНЮ ===\n1. Створити дроїда\n2. Показати список\n3. Бій 1 на 1\n4. Командний бій\n5. Записати бій\n6. Відтворити бій\n0. Вихід\n\nВибір: ");
}

private static int readInt() { try { return Integer.parseInt(sc.nextLine().trim()); } catch(Exception e) { return -1; } }

private static void createDroid() {
    System.out.println("Виберіть тип: 1.Attack 2.Defender 3.Healer 4.Sniper");
    int t = readInt(); System.out.print("Ім'я: "); String name = sc.nextLine().trim();
    Droid d = switch (t) {
        case 1 -> new AttackDroid(name);
        case 2 -> new DefenderDroid(name);
        case 3 -> new HealerDroid(name);
        case 4 -> new SniperDroid(name);
        default -> null;
    };
    if (d != null) {
// equip default weapon
        d.equip(new LaserGun()); pool.add(d); System.out.println("Створено: " + d.shortStr());
    }
}

private static void listDroids() {
    if (pool.isEmpty()) { System.out.println("Нема дроїдів"); return; }
    for (int i=0;i<pool.size();i++) System.out.println((i+1)+". " + pool.get(i).shortStr());
}

private static void oneOnOne() {
    if (pool.size() < 2) { System.out.println("Створіть хоча б 2 дроїди"); return; }
    listDroids(); System.out.print("Виберіть першого (номер): "); int i1 = readInt()-1;
    System.out.print("Виберіть другого (номер): "); int i2 = readInt()-1;
    if (i1<0||i2<0||i1>=pool.size()||i2>=pool.size()||i1==i2) { System.out.println("Невірні індекси"); return; }
    Arena arena = chooseArena();
    new Battle(pool.get(i1), pool.get(i2), logger, arena).start();
}

private static Arena chooseArena() {
    System.out.println("Оберіть арену: 1. Default 2. Sandstorm 3. Forest 4. Volcano");
    int c = readInt(); return switch(c) {
        case 2 -> Arenas.SANDSTORM;
        case 3 -> Arenas.FOREST;
        case 4 -> Arenas.VOLCANO;
        default -> Arenas.DEFAULT;
    };
}

private static void teamBattle() {
    if (pool.size() < 4) { System.out.println("Створіть хоча б 4 дроїди"); return; }
    System.out.println("Формування команд: виберіть індекси через пробіл для команди 1 (наприклад: 1 2)"); listDroids();
    System.out.print("Команда 1: "); String line1 = sc.nextLine(); System.out.print("Команда 2: "); String line2 = sc.nextLine();
    List<Droid> t1 = parseIndices(line1); List<Droid> t2 = parseIndices(line2);
    if (t1.isEmpty() || t2.isEmpty()) { System.out.println("Невірні команди"); return; }
    Arena arena = chooseArena();
    System.out.println("Оберіть стратегію для Команди1: 1.RANDOM 2.LOWEST_HP 3.HIGHEST_DAMAGE 4.ROUND_ROBIN");
    Strategy s1 = Strategy.values()[Math.max(0, readInt()-1)];
    System.out.println("Оберіть стратегію для Команди2:");
    Strategy s2 = Strategy.values()[Math.max(0, readInt()-1)];
    new TeamBattle(t1,t2,logger,arena,s1,s2).start();
}

private static List<Droid> parseIndices(String line) {
    List<Droid> out = new ArrayList<>();
    try {
        String[] parts = line.trim().split("\\s+");
        for (String p: parts) {
            int idx = Integer.parseInt(p)-1; if (idx>=0 && idx<pool.size()) out.add(pool.get(idx));
        }
    } catch (Exception e) {}
    return out;
}
}