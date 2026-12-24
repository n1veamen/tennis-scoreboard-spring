package org.example.dto;

public record MatchResponse(
        PlayerScoreResponse firstPlayer,
        PlayerScoreResponse secondPlayer,
        String winnerName
) {
}