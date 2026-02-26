package com.example.ticket_service.Service;

import com.example.ticket_service.model.DTO.AIRequest;
import com.example.ticket_service.model.DTO.AIResponse;
import com.example.ticket_service.model.Ticket;
import com.example.ticket_service.model.TicketStatus;
import com.example.ticket_service.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public Ticket createTicket(String title, String description, String userEmail) {

        // Call AI Service
        AIRequest aiRequest = new AIRequest();
        aiRequest.setTitle(title);
        aiRequest.setDescription(description);

        AIResponse aiResponse = restTemplate.postForObject(
                "http://localhost:8083/ai/analyze",
                aiRequest,
                AIResponse.class
        );

        // Build Ticket
        Ticket ticket = new Ticket();
        ticket.setTitle(title);
        ticket.setDescription(description);
        ticket.setStatus(TicketStatus.OPEN);
        ticket.setCreatedBy(userEmail);
        ticket.setCreatedAt(LocalDateTime.now());

        if (aiResponse != null) {
            ticket.setCategory(aiResponse.getCategory());
            ticket.setPriority(aiResponse.getPriority());
            ticket.setSuggestedReply(aiResponse.getSuggestedReply());
        }

        return ticketRepository.save(ticket);
    }
}
