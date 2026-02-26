package com.gursimar.support.auth_service.model.Dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
