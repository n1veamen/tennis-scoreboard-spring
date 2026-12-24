package org.example.mapper;

import org.example.dto.CreateMatchRequest;
import org.example.dto.MatchResponse;
import org.example.entity.Match;
import org.example.model.OngoingMatch;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MatchMapper {

    Match toEntity(CreateMatchRequest createMatchRequest);

    MatchResponse toDTO(Match match);

    MatchResponse toDTO(OngoingMatch OngoingMatch);

}
