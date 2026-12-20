package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddPointRequest;
import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.entity.Player;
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
        OngoingMatch ongoingMatch = getMatchByUUID(uuid);
        ongoingMatch.getPlayerScoreByName(
                request.name()
                ).addPoint();
        return matchMapper.toDTO(ongoingMatch);
    }

    public OngoingMatch getMatchByUUID(UUID uuid) {
        OngoingMatch ongoingMatch = ongoingMatchHashMap.get(uuid);
        if (ongoingMatch != null) return ongoingMatch;
        //будущий ексепшн
        //пока его нет:
        return ongoingMatch;
    }

    public void addGame(PlayerScore playerScore) {
        playerScore.addGame();
    }

    public void addSet(PlayerScore playerScore) {
        playerScore.addSet();
    }

    public void addTieBreakPoint(PlayerScore playerScore) {
        playerScore.addTieBreakPoint();
    }

}
