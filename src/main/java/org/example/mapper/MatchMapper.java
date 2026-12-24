package org.example.mapper;

import org.example.dto.CreateMatchRequest;
import org.example.dto.CreateMatchResponse;
import org.example.dto.MatchResponse;
import org.example.dto.PlayerScoreResponse;
import org.example.entity.Match;
import org.example.entity.Player;
import org.example.model.OngoingMatch;
import org.example.model.PlayerScore;
import org.mapstruct.Mapper;

import java.lang.foreign.PaddingLayout;
import java.util.Arrays;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface MatchMapper {
    static final String[] POINT_LABELS = {"0", "15", "30", "40"};

    Match toEntity(CreateMatchRequest createMatchRequest);

    MatchResponse toDTO(Match match);

    default MatchResponse toDTO(OngoingMatch ongoingMatch) {
        PlayerScore firstPlayer = ongoingMatch.getFirstPlayer();
        PlayerScore secondPlayer = ongoingMatch.getSecondPlayer();

        return new MatchResponse(
                new PlayerScoreResponse(
                        firstPlayer.getName(),
                        POINT_LABELS[firstPlayer.getPoints()],
                        firstPlayer.getGames(),
                        firstPlayer.getSets(),
                        null
                        ),
                new PlayerScoreResponse(
                        secondPlayer.getName(),
                        POINT_LABELS[secondPlayer.getPoints()],
                        secondPlayer.getGames(),
                        secondPlayer.getSets(),
                        null
                ),
                ongoingMatch.getWinnerName()
        );

    }
}
