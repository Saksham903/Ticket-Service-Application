package com.example.analytics_service.Repositories;


import com.example.analytics_service.Model.TicketMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface TicketMetricsRepository
        extends JpaRepository<TicketMetrics, LocalDate> {
}
