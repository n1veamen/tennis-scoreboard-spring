package org.example.dto;

import java.util.List;

public record MatchesPageResponse(
        List<ResponseMatchDTO> matches,
        int currentPage,
        int totalPages
) {
}
