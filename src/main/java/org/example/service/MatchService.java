package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.dto.MatchesPageResponse;
import org.example.dto.ResponseMatchDTO;
import org.example.entity.Match;
import org.example.mapper.MatchMapper;
import org.example.repository.MatchRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchService {

    public final MatchRepository matchRepository;
    public final MatchMapper matchMapper;

    public void createMatch(CreateMatchRequest matchDTO) {
        matchRepository.save(matchMapper.toEntity(matchDTO));
    }

    public MatchesPageResponse getMatchesByPlayerName(String playerName) {

        Page<Match> matchPage = matchRepository.findMatchesByPlayersName(playerName, null);

        List<MatchResponse> matchList = matchPage.getContent().stream()
                .map(matchMapper::toDTO)
                .collect(Collectors.toList());

        var response = new MatchesPageResponse(
                matchList,
                matchPage.getNumber(),
                matchPage.getTotalPages()
        );

        return response;
    }
}
