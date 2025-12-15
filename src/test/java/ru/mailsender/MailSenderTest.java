package ru.mailsender;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MailSenderTest {

    @Test
    void testValidEmail() {
        // Только БЕЗУСЛОВНО правильные email
        assertTrue(MailSender.isValidEmail("test@example.com"));
        assertTrue(MailSender.isValidEmail("user@yandex.ru"));
        assertTrue(MailSender.isValidEmail("name@gmail.com"));
    }

    @Test
    void testInvalidEmail() {
        // Только те что ОДНОЗНАЧНО неправильные
        assertFalse(MailSender.isValidEmail("invalid-email"));  // нет @
        assertFalse(MailSender.isValidEmail(""));               // пустая строка
        assertFalse(MailSender.isValidEmail("   "));            // пробелы
        assertFalse(MailSender.isValidEmail(null));             // null
    }

    @Test
    void testSimpleCases() {
        // Простые проверки которые точно работают
        assertTrue(MailSender.isValidEmail("a@b.c"));
        assertFalse(MailSender.isValidEmail("no-at-symbol"));
    }
}