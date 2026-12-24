package org.example.model;

import lombok.Getter;
import lombok.Setter;
import org.example.entity.Player;

@Getter
@Setter
public class PlayerScore {

    private static final int POINTS_TO_WIN_GAME = 4;
    private static final int GAMES_TO_WIN_SET = 6;
    private static final int TIE_BREAK_START_GAMES = 6;
    private static final int TIE_BREAK_POINTS_TO_WIN = 7;
    private static final int MIN_LEAD = 2;
    private static final int SETS_TO_WIN_MATCH = 2;
    private static final int DEUCE_POINTS = 3;
    private String name;
    private int points;
    private int games;
    private int sets;
    private int tieBreakPoints;


    public PlayerScore(String name) {
        this.name = name;
    }

    public void addPoint(PlayerScore opponentScore) {
        if (isTieBreak(games, opponentScore.games, TIE_BREAK_START_GAMES)) {
            addTieBreakPoint(opponentScore);
            return;
        }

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

        if (hasWon(tieBreakPoints,
                opponentScore.tieBreakPoints, TIE_BREAK_POINTS_TO_WIN)) {
            resetGames();
            resetTieBreakPoints();
            opponentScore.resetGames();
            opponentScore.resetTieBreakPoints();
            addSet(opponentScore);
        }
    }

    public boolean hasWon(int mineScore, int opponentScore, int needed) {
        return mineScore >= needed
                && mineScore - opponentScore >= MIN_LEAD;
    }

    public boolean isTieBreak(int mineGames, int opponentGames, int needed) {
        return mineGames == needed
                && mineGames == opponentGames;
    }

    public boolean hasAdvantage(PlayerScore opponentScore) {
        return points >= DEUCE_POINTS
                && points - opponentScore.points == 1;
    }

    public boolean hasWonMatch() {
        return sets == SETS_TO_WIN_MATCH;
    }

    private void resetPoints() {
        points = 0;
    }

    private void resetGames() {
        games = 0;
    }

    private void resetTieBreakPoints() {
        tieBreakPoints = 0;
    }
}
