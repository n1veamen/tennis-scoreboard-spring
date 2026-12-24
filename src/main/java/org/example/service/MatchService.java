package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.dto.MatchesPageResponse;
import org.example.entity.Match;
import org.example.mapper.MatchMapper;
import org.example.repository.MatchRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchService {
    private static final int PAGE_SIZE = 10;
    private final MatchRepository matchRepository;
    private final MatchMapper matchMapper;


    public MatchResponse createMatch(CreateMatchRequest matchDTO) {
        Match match = new Match();

        return matchMapper.toDTO(
                matchRepository.save(match)
        );
    }

    public MatchesPageResponse getAll(int page, String playerName) {

        Page<Match> matchPage;

        if (playerName == null || playerName.isBlank()) {
            matchPage = matchRepository.findAll(
                    PageRequest.of(page, PAGE_SIZE)
            );
        } else {
            matchPage = matchRepository.findMatchesByPlayersName(playerName,
                    PageRequest.of(page, PAGE_SIZE));
        }

        List<MatchResponse> matchResponseList = matchPage.getContent().stream()
                .map(matchMapper::toDTO)
                .toList();

        return new MatchesPageResponse(
                matchResponseList,
                matchPage.getNumber(),
                matchPage.getTotalPages()
        );
    }
}
