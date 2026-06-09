package com.abhishek.ticket_flow.controller;

import com.abhishek.ticket_flow.dto.TicketRequest;
import com.abhishek.ticket_flow.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    // Ticket Create API
    @PostMapping("/create")
    public ResponseEntity<?> createTicket(@RequestBody TicketRequest request, Principal principal) {

        String loggedInUserEmail = principal.getName();
        
        return ResponseEntity.ok(ticketService.createTicket(request, loggedInUserEmail));
    }
    
    @Autowired
    private com.abhishek.ticket_flow.repository.TicketRepository ticketRepository;

    // Sabhi tickets dekhne ke liye (For Admin/Testing)
    @GetMapping("/all")
    public ResponseEntity<?> getAllTickets() {
        return ResponseEntity.ok(ticketRepository.findAll());
    }

}