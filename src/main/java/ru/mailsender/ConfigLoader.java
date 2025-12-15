package ru.mailsender;

import java.io.*;
import java.util.Properties;

public class ConfigLoader {
    private final Properties properties;

    public ConfigLoader(String filename) throws IOException {
        properties = new Properties();

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(filename)) {
            if (input == null) {
                throw new FileNotFoundException("Файл конфигурации не найден: " + filename);
            }
            properties.load(input);
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}