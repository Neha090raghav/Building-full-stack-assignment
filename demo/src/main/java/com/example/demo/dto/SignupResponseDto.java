package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class SignupResponseDto {
    private Long id;

    public SignupResponseDto(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    private String username;
}
