package com.example.ticket_service.repository;

import com.example.ticket_service.model.Ticket;
import com.example.ticket_service.model.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // USER → see own tickets
    List<Ticket> findByCreatedBy(String email);

    // AGENT → see assigned tickets
    List<Ticket> findByAssignedTo(String email);

    // ADMIN → filter by status
    List<Ticket> findByStatus(TicketStatus status);
}
