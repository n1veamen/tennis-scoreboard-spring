package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddPointRequest;
import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.dto.MatchesPageResponse;
import org.example.service.MatchService;
import org.example.service.OngoingMatchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/matches")
@RequiredArgsConstructor
public class MatchesController {
    private final MatchService matchService;
    private final OngoingMatchService ongoingMatchService;

    @PostMapping
    public ResponseEntity<MatchResponse> createMatch(@RequestBody CreateMatchRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                matchService.createMatch(request)
        );
    }

    @PostMapping("/{uuid}/point")
    public ResponseEntity<MatchResponse> addPoint(
            @RequestBody AddPointRequest request,
            @PathVariable UUID uuid
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ongoingMatchService.addPoint(request, uuid)
        );
    }

    @GetMapping("{uuid}")
    public ResponseEntity<MatchResponse> getMatch(@PathVariable UUID uuid) {
        return ResponseEntity.status(HttpStatus.OK).body(
                ongoingMatchService.getMatchByUUID(uuid)
        );
    }

    @GetMapping
    public ResponseEntity<MatchesPageResponse> getMatches(
            @RequestParam(defaultValue = "0", name = "page") int page,
            @RequestParam(required = false, name = "player_name") String playerName
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(
                matchService.getAll(page, playerName)
        );
    }
}
