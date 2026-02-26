package com.example.analytics_service.Model;


import lombok.Data;

@Data
public class TicketEventDTO {

    private Long ticketId;
    private TicketEventType eventType;

    private String title;
    private String description;
    private String status;

    private String createdBy;
    private String assignedTo;
}

