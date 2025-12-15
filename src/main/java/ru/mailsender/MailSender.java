package ru.mailsender;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class MailSender {
    private final String host;
    private final int port;
    private final boolean sslEnabled;
    private final String username;
    private final String password;
    private final String fromEmail;

    public MailSender(ConfigLoader config) {
        this.host = config.getProperty("mail.smtp.host");
        this.port = Integer.parseInt(config.getProperty("mail.smtp.port"));
        this.sslEnabled = Boolean.parseBoolean(config.getProperty("mail.smtp.ssl.enable"));
        this.username = config.getProperty("mail.username");
        this.password = config.getProperty("mail.password");
        this.fromEmail = config.getProperty("mail.from");
    }

    // Метод для проверки валидности email (принцип переиспользования кода)
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public void sendEmail(String toEmail, String subject, String text) throws MessagingException {
        // Проверка email перед отправкой
        if (!isValidEmail(toEmail)) {
            throw new IllegalArgumentException("Неверный формат email: " + toEmail);
        }

        // Настройка свойств SMTP
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", port);

        if (sslEnabled) {
            props.put("mail.smtp.ssl.enable", "true");
            props.put("mail.smtp.socketFactory.port", String.valueOf(port));
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        } else {
            props.put("mail.smtp.starttls.enable", "true");
        }

        // Создание сессии
        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        // Создание сообщения
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(fromEmail));
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(toEmail));
        message.setSubject(subject);
        message.setText(text);

        // Отправка
        Transport.send(message);
    }
}