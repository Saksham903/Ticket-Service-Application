package com.example.Notification_service.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TicketEventDTO {

    private Long ticketId;
    private String title;
    private String status;
    private String assignedTo;
    private String eventType; // CREATED, ASSIGNED, AI_SUGGESTED
    private String createdBy;
    private String category;
    private String priority;
    private String suggestedReply;


    @KafkaListener(
            topics = "ticket-events",
            groupId = "notification-group"
    )
    public void listen(TicketEventDTO event) {
        System.out.println("Received event: " + event);
    }
}

