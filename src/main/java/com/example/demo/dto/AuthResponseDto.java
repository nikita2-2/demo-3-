package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponseDto {
    private String token;
    private String type = "Bearer";
    private Long userId;

    public AuthResponseDto(String token, Long userId) {
        this.token = token;
        this.userId = userId;
    }
}