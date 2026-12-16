package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.example.entity.Player;

import java.util.HashMap;
import java.util.UUID;

@Getter
@Setter
public class OngoingMatch {

    public OngoingMatch(PlayerScore firstPlayerScore, PlayerScore secondPlayerScore) {
        this.firstPlayerScore = firstPlayerScore;
        this.secondPlayerScore = secondPlayerScore;
    }

    private static HashMap<UUID, OngoingMatch> ongoingMatchHashMap;
    private PlayerScore firstPlayerScore;
    private PlayerScore secondPlayerScore;
    private String winnerName;
    private boolean tieBreak;

    public PlayerScore getPlayerScoreByName(String name) {
        if (firstPlayerScore.getName().equals(name)) return firstPlayerScore;
        if (secondPlayerScore.getName().equals(name)) return secondPlayerScore;
        throw new IllegalArgumentException("нет игрока с таким именем: " + name);
    }

}
