package com.example.notificationservice.service;

import com.example.notificationservice.dto.NotificationRequest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(NotificationRequest notification) {

        String subjectSUCCESS = "Votre commande #" + notification.getOrderId() + " a été confirmée";
        String messageSUCCESS = "Bonjour " + notification.getClientName() + ",\n\n"
                + "Votre paiement d’un montant de " + notification.getTotal() + " MAD a été validé avec succès.\n"
                + "Votre commande #" + notification.getOrderId() + " est maintenant confirmée.\n\n"
                + "Merci pour votre confiance.";
        String subjectFAILED = "Échec du paiement pour la commande #" + notification.getOrderId();
        String messageFAILED = "Bonjour " + notification.getClientName() + ",\n\n"
                + "Votre paiement pour la commande #" + notification.getOrderId() + " a été refusé.\n"
                + "Aucun montant n’a été débité.\n\n"
                + "Veuillez réessayer ou utiliser un autre moyen de paiement.";

        String subjectFALLBACK = "Service de paiement indisponible";
        String messageFALLBACK = "Bonjour " + notification.getClientName() + ",\n\n"
                + "Nous n’avons pas pu traiter votre paiement car notre service de paiement est indisponible.\n"
                + "Votre commande #" + notification.getOrderId() + " a été automatiquement annulée.\n\n"
                + "Veuillez réessayer plus tard.";
        String message = null ;
        String subject= null ;
        switch (notification.getStatus()) {
            case "SUCCESS":
                message = messageSUCCESS;
                subject = subjectSUCCESS;
                break;
            case "FAILED":
                message = messageFAILED;
                subject = subjectFAILED;
                break;
            case "FALLBACK":
                message = messageFALLBACK;
                subject = subjectFALLBACK;
                break;
            default:
                break;
        }
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(notification.getEmail());
        mail.setSubject(subject);
        mail.setText(message);

        mailSender.send(mail);

        System.out.println("EMAIL SENT TO: " + notification.getEmail());
    }
}

