package com.example.Notification_service.Listener;

import com.example.Notification_service.Dto.TicketEventDTO;
//import com.example.Notification_service.Service.EmailNotificationService;
import com.example.Notification_service.Service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class TicketEventListener {

    private final NotificationService notificationService;
    private final ObjectMapper objectMapper = new ObjectMapper();
//    private final EmailNotificationService emailNotificationService;

    @KafkaListener(
            topics = "ticket-events",
            groupId = "notification-group",
            containerFactory = "kafkaListenerContainerFactory"
    )

    public void listen(byte[] message) {

        try {
            TicketEventDTO event =
                    objectMapper.readValue(message, TicketEventDTO.class);

            log.info("📩 Ticket Event received: {}", event);
            notificationService.process(event);

        } catch (Exception e) {
            log.error("❌ Failed to process Kafka message", e);
        }
    }
}
