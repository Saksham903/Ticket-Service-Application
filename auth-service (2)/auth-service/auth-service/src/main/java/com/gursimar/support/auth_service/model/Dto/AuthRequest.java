package com.gursimar.support.auth_service.model.Dto;

import lombok.Data;


    @Data
    public class AuthRequest {
        private String username;
        private String email;
        private String password;
    }

