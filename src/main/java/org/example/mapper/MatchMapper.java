package org.example.mapper;

import org.example.dto.CreateMatchDTO;
import org.example.dto.ResponseMatchDTO;
import org.example.entity.Match;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MatchMapper {

    Match toEntity(CreateMatchDTO matchDTO);

    ResponseMatchDTO toDTO(Match match);

}
