package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.AddPointRequest;
import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.dto.MatchesPageResponse;
import org.hibernate.query.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/matches")
@RequiredArgsConstructor
public class MatchesController {

    @PostMapping
    public ResponseEntity<Void> createMatch(@RequestBody CreateMatchRequest request) {
        //matchServise.createMatch(request)
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/{uuid}/point")
    public ResponseEntity<MatchResponse> addPoint(
            @RequestBody AddPointRequest request,
            @PathVariable UUID uuid
    ) {
        //matchServise.addPoint(request, uuid)
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("{uuid}")
    public ResponseEntity<MatchResponse> getMatch(@PathVariable UUID uuid) {
        //matchService.getMatch(uuid)
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<MatchesPageResponse>> getMatches(
            @RequestParam int page,
            @RequestParam String player_name
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
