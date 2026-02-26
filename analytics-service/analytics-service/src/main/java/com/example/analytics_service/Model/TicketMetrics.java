package com.example.analytics_service.Model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "ticket_metrics")
@Data
public class TicketMetrics {

    @Id
    private LocalDate metricDate;

    private int ticketsCreated;
    private int ticketsAssigned;
    private int ticketsClosed;
}
