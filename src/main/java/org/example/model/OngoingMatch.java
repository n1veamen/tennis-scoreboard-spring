package org.example.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OngoingMatch {

    private PlayerScore firstPlayer;
    private PlayerScore secondPlayer;
    private String winnerName;

    public OngoingMatch(
            @NotBlank PlayerScore firstPlayer,
            @NotBlank PlayerScore secondPlayer)
    {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
    }

    public PlayerScore getPlayerScoreByName(String name) {
        if (firstPlayer.getName().equals(name)) return firstPlayer;
        if (secondPlayer.getName().equals(name)) return secondPlayer;
        throw new IllegalArgumentException("нет игрока с таким именем: " + name);
    }

    public PlayerScore getOpponentScore(PlayerScore playerScore) {
        if (playerScore == firstPlayer) return secondPlayer;
        return firstPlayer;
    }

    public void addPoint(String playerName) {
        if (isMatchFinished()) return;

        PlayerScore playerScore = getPlayerScoreByName(playerName);
        playerScore.addPoint(
                getOpponentScore(playerScore)
        );

        if (playerScore.hasWonMatch()) {
            setWinnerName(playerScore.getName());
        }
    }

    private boolean isMatchFinished() {
        return winnerName != null;
    }

}
