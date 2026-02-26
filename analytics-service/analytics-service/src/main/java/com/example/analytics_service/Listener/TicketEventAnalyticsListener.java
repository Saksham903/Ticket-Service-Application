package com.example.analytics_service.Listener;

import com.example.analytics_service.Model.TicketEventDTO;
import com.example.analytics_service.Model.TicketEventType;
import com.example.analytics_service.Model.AgentMetrics;
import com.example.analytics_service.Model.TicketMetrics;
import com.example.analytics_service.Repositories.AgentMetricsRepository;
import com.example.analytics_service.Repositories.TicketMetricsRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Slf4j
@Service
@RequiredArgsConstructor
public class TicketEventAnalyticsListener {

    private final TicketMetricsRepository ticketMetricsRepo;
    private final AgentMetricsRepository agentMetricsRepo;

    @KafkaListener(
            topics = "ticket-events",
            groupId = "analytics-group"
    )
    public void consume(TicketEventDTO event) {

        log.info("📊 Analytics Event Received: {}", event);

        LocalDate today = LocalDate.now();

        TicketMetrics metrics =
                ticketMetricsRepo.findById(today)
                        .orElseGet(() -> {
                            TicketMetrics tm = new TicketMetrics();
                            tm.setMetricDate(today);
                            return tm;
                        });

        if (event.getEventType() == TicketEventType.TICKET_CREATED) {
            metrics.setTicketsCreated(metrics.getTicketsCreated() + 1);
        }

        if (event.getEventType() == TicketEventType.TICKET_ASSIGNED) {
            metrics.setTicketsAssigned(metrics.getTicketsAssigned() + 1);
            updateAgentMetrics(event.getAssignedTo());
        }

        if (event.getEventType() == TicketEventType.TICKET_STATUS_CHANGED
                && "CLOSED".equalsIgnoreCase(event.getStatus())) {

            metrics.setTicketsClosed(metrics.getTicketsClosed() + 1);
        }

        ticketMetricsRepo.save(metrics);
    }

    private void updateAgentMetrics(String agentEmail) {

        if (agentEmail == null) return;

        AgentMetrics agentMetrics =
                agentMetricsRepo.findById(agentEmail)
                        .orElseGet(() -> {
                            AgentMetrics am = new AgentMetrics();
                            am.setAgentEmail(agentEmail);
                            return am;
                        });

        agentMetrics.setTicketsAssigned(
                agentMetrics.getTicketsAssigned() + 1
        );

        agentMetricsRepo.save(agentMetrics);
    }
}
