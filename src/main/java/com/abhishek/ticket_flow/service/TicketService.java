package com.abhishek.ticket_flow.service;

import com.abhishek.ticket_flow.dto.TicketRequest;
import com.abhishek.ticket_flow.entity.Ticket;
import com.abhishek.ticket_flow.entity.User;
import com.abhishek.ticket_flow.entity.enums.TicketPriority;
import com.abhishek.ticket_flow.repository.TicketRepository;
import com.abhishek.ticket_flow.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    public Ticket createTicket(TicketRequest request, String email) {
        // 1. Email se logged-in user (Client) nikalo
        User client = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Nayi ticket banao
        Ticket ticket = new Ticket();
        ticket.setTitle(request.getTitle());
        ticket.setDescription(request.getDescription());
        ticket.setClient(client);

        // 3. AUTO-PRIORITY MAPPING LOGIC
        ticket.setPriority(calculatePriority(request.getDescription()));

        // 4. Database mein save karo
        return ticketRepository.save(ticket);
    }

    // Yeh function text padh kar priority decide karta hai
    private TicketPriority calculatePriority(String description) {
        String lowerDesc = description.toLowerCase();
        
        if (lowerDesc.contains("server down") || lowerDesc.contains("payment fail") || lowerDesc.contains("crash")) {
            return TicketPriority.URGENT;
        } else if (lowerDesc.contains("urgent") || lowerDesc.contains("asap") || lowerDesc.contains("fast")) {
            return TicketPriority.HIGH;
        } else if (lowerDesc.contains("how to") || lowerDesc.contains("query")) {
            return TicketPriority.LOW;
        }
        
        return TicketPriority.MEDIUM; // Default priority
    }
}