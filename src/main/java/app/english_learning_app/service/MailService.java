package app.english_learning_app.service;

import app.english_learning_app.config.AppProperties;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@Async
@RequiredArgsConstructor
@Slf4j
public class MailService {

    @Autowired
    private JavaMailSender emailSender;

    @Autowired
    private AppProperties appProperties;
//    @Value("${spring.mail.username}")
//    private String sender;

    public void sendEmail(String to, String subject, String body) {
        try {

            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(appProperties.getMailUsername());
            message.setTo(to);
            message.setSubject(subject);
            String signature = "\n\nBest Regards,\n" +
                    "English learning with Farid\n";

            message.setText(body + signature) ;
            emailSender.send(message);
            log.info("Email sent successfully!");

        } catch (Exception ex) {
            log.info("Failed to send email: " + ex.getMessage());
        }
    }
}
