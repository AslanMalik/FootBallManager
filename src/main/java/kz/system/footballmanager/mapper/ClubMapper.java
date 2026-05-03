package kz.system.footballmanager.mapper;

import kz.system.footballmanager.dto.ClubDTO;
import kz.system.footballmanager.entity.Club;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClubMapper {
    ClubDTO toDto(Club club);
    Club toEntity(ClubDTO dto);
}
