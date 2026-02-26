package com.example.ticket_service.Controller;

import com.example.ticket_service.model.DTO.CreateTicketRequest;
import com.example.ticket_service.model.Ticket;
import com.example.ticket_service.model.TicketStatus;
import com.example.ticket_service.repository.TicketRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;

    public TicketController(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    //  USER → Create Ticket
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public Ticket createTicket(
            @RequestBody CreateTicketRequest request,
            Authentication authentication
    ) {
        Ticket ticket = new Ticket();

        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCreatedBy(authentication.getName());
        ticket.setCreatedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    // ADMIN → Assign Ticket to Agent
    @PutMapping("/{id}/assign")
    @PreAuthorize("hasRole('ADMIN')")
    public Ticket assignTicket(
            @PathVariable Long id,
            @RequestParam String agentEmail
    ) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setAssignedTo(agentEmail);
        ticket.setStatus(TicketStatus.IN_PROGRESS);

        return ticketRepository.save(ticket);
    }

    // AGENT → Update Ticket Status
    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('AGENT')")
    public Ticket updateStatus(
            @PathVariable Long id,
            @RequestParam TicketStatus status
    ) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ticket.setStatus(status);

        return ticketRepository.save(ticket);
    }
}
