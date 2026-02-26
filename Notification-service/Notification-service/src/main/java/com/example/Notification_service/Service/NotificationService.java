package com.example.Notification_service.Service;

import com.example.Notification_service.Dto.TicketEventDTO;

public interface NotificationService {
    void process(TicketEventDTO event);
}
