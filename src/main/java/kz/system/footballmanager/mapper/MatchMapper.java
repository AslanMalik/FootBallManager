package kz.system.footballmanager.mapper;

import kz.system.footballmanager.dto.MatchDTO;
import kz.system.footballmanager.entity.Match;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MatchMapper {

    @Mapping(source = "homeClub.id", target = "homeClubId")
    @Mapping(source = "homeClub.name", target = "homeClubName")
    @Mapping(source = "awayClub.id", target = "awayClubId")
    @Mapping(source = "awayClub.name", target = "awayClubName")
    MatchDTO toDto(Match match);

    @Mapping(target = "homeClub", ignore = true)
    @Mapping(target = "awayClub", ignore = true)
    Match toEntity(MatchDTO dto);
}
