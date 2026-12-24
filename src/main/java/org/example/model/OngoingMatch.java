package org.example.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OngoingMatch {

    private PlayerScore firstPlayerScore;
    private PlayerScore secondPlayerScore;
    private String winnerName;

    public OngoingMatch(PlayerScore firstPlayerScore, PlayerScore secondPlayerScore) {
        this.firstPlayerScore = firstPlayerScore;
        this.secondPlayerScore = secondPlayerScore;
    }

    public PlayerScore getPlayerScoreByName(String name) {
        if (firstPlayerScore.getName().equals(name)) return firstPlayerScore;
        if (secondPlayerScore.getName().equals(name)) return secondPlayerScore;
        throw new IllegalArgumentException("нет игрока с таким именем: " + name);
    }

    public PlayerScore getOpponentScore(PlayerScore playerScore) {
        if (playerScore == firstPlayerScore) return secondPlayerScore;
        return firstPlayerScore;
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
