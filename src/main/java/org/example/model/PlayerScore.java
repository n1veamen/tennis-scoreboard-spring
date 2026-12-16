package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlayerScore {

    public PlayerScore(String name) {
        this.name = name;
    }

    String name;
    int points;
    int games;
    int sets;
    int tieBreakPoints;
}
