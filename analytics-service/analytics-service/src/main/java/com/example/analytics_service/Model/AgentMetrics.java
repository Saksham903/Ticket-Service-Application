package com.example.analytics_service.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "agent_metrics")
@Data
public class AgentMetrics {

    @Id
    private String agentEmail;

    private int ticketsAssigned;
}