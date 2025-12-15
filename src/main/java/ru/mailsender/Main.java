package ru.mailsender;

import ru.mailsender.models.Recipient;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Mail Sender App ===");
        System.out.println("Курсовой проект по рассылке почты");
        System.out.println();

        try {
            // 1. Загружаем настройки
            System.out.println("1. Загрузка конфигурации...");
            ConfigLoader config = new ConfigLoader("config.properties");

            // 2. Читаем получателей
            System.out.println("2. Чтение списка получателей...");
            FileReader fileReader = new FileReader();
            List<Recipient> recipients = fileReader.readRecipients("addresses.csv");

            if (recipients.isEmpty()) {
                System.out.println("Ошибка: Список получателей пуст!");
                return;
            }

            System.out.println("   Найдено получателей: " + recipients.size());

            // 3. Читаем шаблон письма
            System.out.println("3. Чтение шаблона письма...");
            String template = fileReader.readTemplate("template.txt");

            // 4. Создаем отправитель
            System.out.println("4. Инициализация почтового отправителя...");
            MailSender mailSender = new MailSender(config);

            // 5. Отправляем письма
            System.out.println("5. Начинаем отправку писем...");
            System.out.println();

            int sentCount = 0;
            for (Recipient recipient : recipients) {
                try {
                    // Подставляем имя в шаблон
                    String personalizedText = template.replace("{name}", recipient.getName());

                    // Отправляем письмо
                    mailSender.sendEmail(
                            recipient.getEmail(),
                            "Информационное сообщение",
                            personalizedText
                    );

                    sentCount++;
                    System.out.println("✓ Отправлено: " + recipient.getEmail() + " (" + recipient.getName() + ")");

                    // Пауза между отправками
                    Thread.sleep(1000);

                } catch (Exception e) {
                    System.err.println("✗ Ошибка для " + recipient.getEmail() + ": " + e.getMessage());
                }
            }

            System.out.println();
            System.out.println("=== РЕЗУЛЬТАТ ===");
            System.out.println("Успешно отправлено: " + sentCount + " из " + recipients.size() + " писем");
            System.out.println("Программа завершена успешно!");

        } catch (Exception e) {
            System.err.println("КРИТИЧЕСКАЯ ОШИБКА: " + e.getMessage());
            e.printStackTrace();
        }
    }
}