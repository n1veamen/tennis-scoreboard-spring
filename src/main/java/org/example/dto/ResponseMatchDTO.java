package org.example.dto;

public record ResponseMatchDTO(
    PlayerScoreResponse firstPlayerName,
    PlayerScoreResponse secondPlayerName,
    String winnerName
) {
}