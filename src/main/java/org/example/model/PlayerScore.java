package org.example.model;

import lombok.Getter;
import lombok.Setter;
import org.aspectj.apache.bcel.generic.RET;
import org.example.entity.Player;

@Getter
@Setter
public class PlayerScore {

    private String name;
    private int points;
    private int games;
    private int sets;
    private int tieBreakPoints;

    private static final int POINTS_TO_WIN_GAME = 4;
    private static final int GAMES_TO_WIN_SET = 6;
    private static final int TIE_BREAK_START_GAMES = 6;
    private static final int TIE_BREAK_POINTS_TO_WIN = 7;
    private static final int MIN_LEAD = 2;
    private static final int SETS_TO_WIN_MATCH = 2;


    public PlayerScore(String name) {
        this.name = name;
    }

    public void addPoint(PlayerScore opponentScore) {
        points++;

        if (hasWon(points, opponentScore.points, POINTS_TO_WIN_GAME)) {
            addGame(opponentScore);
            resetPoints();
            opponentScore.resetPoints();
        }
    }

    public void addGame(PlayerScore opponentScore) {
        games++;

        if (hasWon(games, opponentScore.games, GAMES_TO_WIN_SET)) {
            addSet(opponentScore);
            resetGames();
            opponentScore.resetGames();
        }
    }

    public void addSet(PlayerScore opponentScore) {
        sets++;
    }

    public void addTieBreakPoint(PlayerScore opponentScore) {
        tieBreakPoints++;
    }

    public boolean hasWon(int mineScore, int opponentScore, int needed) {
        if (mineScore >= needed
                && mineScore - opponentScore >= MIN_LEAD) return true;
        return false;
    }

    private void resetPoints() {
        points = 0;
    }

    private void resetGames() {
        games = 0;
    }


}
