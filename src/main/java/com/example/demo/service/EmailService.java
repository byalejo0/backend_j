package com.example.demo.service;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarCorreo(String destinatario, String token) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        if (destinatario == null || token == null) {
            throw new IllegalArgumentException("Email o token no pueden ser nulos");
        }
        helper.setTo(destinatario);
        helper.setSubject("Verificación de correo");
        helper.setText("<h1>Hola!</h1>" +
                "<p>Gracias por registrarte en <b>MiApp</b>.</p>" +
                "<p>Tu token de verificación es: <b>" + token + "</b></p>" +
                "<p><a href='https://midominio.com/verify?token=" + token + "'>Haz clic aquí para verificar</a></p>",
                true);
        mailSender.send(message);
    }
}
