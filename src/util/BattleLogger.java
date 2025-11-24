package util;


import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class BattleLogger {
    private final List<String> logs = new ArrayList<>();
    private final String fileName = "battle_log.txt";


    public void log(String s) { logs.add(s); System.out.println("[LOG] " + s); }


    public void save() {
        try (PrintWriter w = new PrintWriter(new FileWriter(fileName))) {
            for (String l : logs) w.println(l);
            System.out.println("Бій збережено у " + fileName);
        } catch (IOException e) { e.printStackTrace(); }
    }


    public void replay() {
        try (BufferedReader r = new BufferedReader(new FileReader(fileName))) {
            String line;
            System.out.println("=== ВІДТВОРЕННЯ БОЮ ===");
            while ((line = r.readLine()) != null) System.out.println(line);
        } catch (IOException e) { System.out.println("Немає файлу збереження."); }
    }
}