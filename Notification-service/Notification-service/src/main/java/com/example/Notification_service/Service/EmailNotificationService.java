package com.example.Notification_service.Service;

import com.example.Notification_service.Dto.TicketEventDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmailNotificationService implements NotificationService {

    private final JavaMailSender mailSender;

    @Override
    public void process(TicketEventDTO event) {

        if (event.getAssignedTo() == null) {
            log.warn("AssignedTo is null, skipping email");
            return;
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("support@yourcompany.com");
        message.setTo(event.getAssignedTo());
        message.setSubject("Ticket " + event.getEventType() + ": " + event.getTitle());

        message.setText("""
                Ticket ID        : %d
                Title            : %s
                Status           : %s
                Category         : %s
                Priority         : %s

                AI Suggested Reply:
                %s

                Created By       : %s
                """.formatted(
                event.getTicketId(),
                event.getTitle(),
                event.getStatus(),
                event.getCategory(),
                event.getPriority(),
                event.getSuggestedReply(),
                event.getCreatedBy()
        ));

        mailSender.send(message);

        log.info("📧 Email sent to {}", event.getAssignedTo());
    }
}
