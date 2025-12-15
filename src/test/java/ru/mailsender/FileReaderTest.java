package ru.mailsender;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для класса FileReader.
 * Проверяют чтение файлов с получателями и шаблонов писем.
 */
class FileReaderTest {

    @Test
    void testReadRecipients() {
        // Arrange
        FileReader reader = new FileReader();

        // Act
        var recipients = reader.readRecipients("addresses.csv");

        // Assert
        assertNotNull(recipients, "Список получателей не должен быть null");
        assertTrue(recipients.size() > 0, "Должен быть хотя бы один получатель");
    }

    @Test
    void testReadTemplate() {
        // Arrange
        FileReader reader = new FileReader();

        // Act
        String template = reader.readTemplate("template.txt");

        // Assert
        assertNotNull(template, "Шаблон не должен быть null");
        assertTrue(template.contains("{name}"), "Шаблон должен содержать {name}");
        assertTrue(template.length() > 10, "Шаблон должен быть не пустым");
    }

    @Test
    void testFileReaderConstructor() {
        // Простой тест на создание объекта
        FileReader reader = new FileReader();
        assertNotNull(reader, "FileReader должен создаваться");
    }
}