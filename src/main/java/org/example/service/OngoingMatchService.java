package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddPointRequest;
import org.example.dto.CreateMatchRequest;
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

    private static MatchRepository matchRepository;
    private static MatchMapper matchMapper;
    private static HashMap<UUID, OngoingMatch> ongoingMatchHashMap;
    private static PlayerRepository playerRepository;

    public void createMatch(CreateMatchRequest request) {
        matchRepository.save(matchMapper.toEntity(request));
    }

    public MatchResponse addPoint(AddPointRequest request, UUID uuid) {
        OngoingMatch currentMatch = getMatchByUUID(uuid);
        PlayerScore playerScore = currentMatch.getPlayerScoreByName(request.name());
        playerScore.setPoints(playerScore.getPoints() + 1);

        return matchMapper.toDTO(currentMatch);
    }

    public OngoingMatch getMatchByUUID(UUID uuid) {
        OngoingMatch ongoingMatch = ongoingMatchHashMap.get(uuid);
        if (ongoingMatch != null) return ongoingMatch;
        //будущий ексепшн
        //пока его нет:
        return ongoingMatch;
    }

}
