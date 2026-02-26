package com.example.ticket_service.model;

import jakarta.persistence.*;
import lombok.Data;
import org.apache.tomcat.util.http.parser.Priority;


import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "tickets")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    private String createdBy;   // user email
    private String assignedTo;  // agent email
    private String category;

//    @Enumerated(EnumType.STRING)
    private String priority;

    @Column(length = 2000)
    private String suggestedReply;
    private LocalDateTime createdAt;

}