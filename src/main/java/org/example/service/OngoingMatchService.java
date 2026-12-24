package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddPointRequest;
import org.example.dto.CreateMatchRequest;
import org.example.dto.CreateMatchResponse;
import org.example.dto.MatchResponse;
import org.example.mapper.MatchMapper;
import org.example.model.OngoingMatch;
import org.example.model.PlayerScore;
import org.example.repository.MatchRepository;
import org.example.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OngoingMatchService {

    private final MatchRepository matchRepository;
    private final MatchMapper matchMapper;
    private final HashMap<UUID, OngoingMatch> ongoingMatchHashMap;
    private final PlayerRepository playerRepository;

    public CreateMatchResponse createMatch(CreateMatchRequest request) {
        UUID matchId = UUID.randomUUID();
        ongoingMatchHashMap.put(
                matchId,
                new OngoingMatch(
                        new PlayerScore(request.firstPlayerName()),
                        new PlayerScore(request.secondPlayerName())
                )
        );

        return new CreateMatchResponse(matchId);
    }

    public MatchResponse addPoint(AddPointRequest request, UUID uuid) {
        OngoingMatch ongoingMatch = ongoingMatchHashMap.get(uuid);
        ongoingMatch.addPoint(request.name());

        return matchMapper.toDTO(ongoingMatch);
    }

    public MatchResponse getMatchByUUID(UUID uuid) {
        OngoingMatch ongoingMatch = ongoingMatchHashMap.get(uuid);

        return matchMapper.toDTO(ongoingMatch);
    }

}
