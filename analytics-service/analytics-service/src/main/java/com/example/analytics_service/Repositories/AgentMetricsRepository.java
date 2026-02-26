package com.example.analytics_service.Repositories;


import com.example.analytics_service.Model.AgentMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentMetricsRepository
        extends JpaRepository<AgentMetrics, String> {
}
