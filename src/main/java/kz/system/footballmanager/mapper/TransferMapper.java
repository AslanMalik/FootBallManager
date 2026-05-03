package kz.system.footballmanager.mapper;

import kz.system.footballmanager.dto.TransferDTO;
import kz.system.footballmanager.entity.Transfer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransferMapper {

    @Mapping(source = "player.id", target = "playerId")
    @Mapping(source = "player.firstName", target = "playerFirstName")
    @Mapping(source = "player.lastName", target = "playerLastName")
    @Mapping(source = "fromClub.id", target = "fromClubId")
    @Mapping(source = "fromClub.name", target = "fromClubName")
    @Mapping(source = "toClub.id", target = "toClubId")
    @Mapping(source = "toClub.name", target = "toClubName")
    TransferDTO toDto(Transfer transfer);

    @Mapping(target = "player", ignore = true)
    @Mapping(target = "fromClub", ignore = true)
    @Mapping(target = "toClub", ignore = true)
    Transfer toEntity(TransferDTO dto);
}
