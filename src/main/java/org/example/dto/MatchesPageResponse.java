package org.example.dto;

import java.util.List;

public record MatchesPageResponse(
        List<MatchResponse> matches,
        int currentPage,
        int totalPages
) {
}
