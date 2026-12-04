package org.example.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateMatchDTO(
        @NotBlank String firstPlayerName,
        @NotBlank String secondPlayerName) {
}
