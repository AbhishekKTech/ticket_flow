package com.abhishek.ticket_flow.dto;
import com.abhishek.ticket_flow.entity.enums.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role;

}
