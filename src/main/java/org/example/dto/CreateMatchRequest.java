package org.example.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateMatchRequest(
        @NotBlank String firstPlayerName,
        @NotBlank String secondPlayerName) {
}
