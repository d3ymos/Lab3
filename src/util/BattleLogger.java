package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BattleLogger {
    private final List<String> logs = new ArrayList<>();
    private final String fileName = "battle_log.txt";

    public void log(String text) {
        logs.add(text);
    }

    public void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (String line : logs) writer.println(line);
            System.out.println("Бій записано у файл: " + fileName);
        } catch (IOException e) {
            System.out.println("Помилка при записі: " + e.getMessage());
        }
    }

    public void replayFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("\n=== ВІДТВОРЕННЯ БОЮ ===");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("========================");
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }
}
