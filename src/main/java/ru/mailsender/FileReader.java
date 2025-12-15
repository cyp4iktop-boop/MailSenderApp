package ru.mailsender;

import ru.mailsender.models.Recipient;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileReader {

    public List<Recipient> readRecipients(String filename) {
        List<Recipient> recipients = new ArrayList<>();

        try {
            Path filePath = Paths.get("src/main/resources", filename);
            List<String> lines = Files.readAllLines(filePath);

            // Пропускаем заголовок и обрабатываем каждую строку
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                String[] parts = line.split(",");

                if (parts.length >= 2) {
                    String email = parts[0].trim();
                    String name = parts[1].trim();
                    recipients.add(new Recipient(email, name));
                }
            }

        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла " + filename + ": " + e.getMessage());
        }

        return recipients;
    }

    public String readTemplate(String filename) {
        try {
            Path filePath = Paths.get("src/main/resources", filename);
            return Files.readString(filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при чтении шаблона: " + e.getMessage());
            return "Добрый день, {name}!\\n\\nЭто информационное сообщение.";
        }
    }
}