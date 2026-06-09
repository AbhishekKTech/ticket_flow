package com.abhishek.ticket_flow.dto;

import lombok.Data;

@Data
public class TicketRequest {
    private String title;
    private String description;
}