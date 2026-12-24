package org.example.dto;

public record MatchResponse(
        PlayerScoreResponse firstPlayerName,
        PlayerScoreResponse secondPlayerName,
        String winnerName
) {
}