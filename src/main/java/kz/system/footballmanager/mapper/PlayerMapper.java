package kz.system.footballmanager.mapper;

import kz.system.footballmanager.dto.PlayerDTO;
import kz.system.footballmanager.entity.Player;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PlayerMapper {

    @Mapping(source = "club.id", target = "clubId")
    @Mapping(source = "club.name", target = "clubName")
    PlayerDTO toDto(Player player);

    @Mapping(target = "club", ignore = true)
    Player toEntity(PlayerDTO dto);
}
