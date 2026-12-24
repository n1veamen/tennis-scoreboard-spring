package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddPointRequest;
import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.mapper.MatchMapper;
import org.example.model.OngoingMatch;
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

    public MatchResponse createMatch(CreateMatchRequest request) {
        return matchMapper.toDTO(
                matchRepository.save(
                        matchMapper.toEntity(request)
                )
        );
    }

    public MatchResponse addPoint(AddPointRequest request, UUID uuid) {
        OngoingMatch ongoingMatch = ongoingMatchHashMap.get(uuid);
        ongoingMatch.addPoint(request.name());

        return matchMapper.toDTO(ongoingMatch);
    }

    public MatchResponse getMatchByUUID(UUID uuid) {
        OngoingMatch ongoingMatch = ongoingMatchHashMap.get(uuid);
        if (ongoingMatch != null) {
            //exeption
        }

        return matchMapper.toDTO(ongoingMatch);
    }

}
