package kz.system.footballmanager.service;

import kz.system.footballmanager.dto.TransferDTO;
import kz.system.footballmanager.entity.Club;
import kz.system.footballmanager.entity.Player;
import kz.system.footballmanager.entity.Transfer;
import kz.system.footballmanager.mapper.TransferMapper;
import kz.system.footballmanager.repository.ClubRepository;
import kz.system.footballmanager.repository.PlayerRepository;
import kz.system.footballmanager.repository.TransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TransferService {

    private final TransferRepository transferRepository;
    private final PlayerRepository playerRepository;
    private final ClubRepository clubRepository;
    private final TransferMapper transferMapper;

    public TransferService(TransferRepository transferRepository,
                           PlayerRepository playerRepository,
                           ClubRepository clubRepository,
                           TransferMapper transferMapper) {
        this.transferRepository = transferRepository;
        this.playerRepository = playerRepository;
        this.clubRepository = clubRepository;
        this.transferMapper = transferMapper;
    }

    @Transactional(readOnly = true)
    public List<TransferDTO> findAll() {
        return transferRepository.findAll().stream()
                .map(transferMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public TransferDTO findById(Long id) {
        return transferRepository.findById(id)
                .map(transferMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Transfer not found: " + id));
    }

    public TransferDTO save(TransferDTO dto) {
        Transfer transfer = transferMapper.toEntity(dto);

        Player player = playerRepository.findById(dto.getPlayerId())
                .orElseThrow(() -> new RuntimeException("Player not found: " + dto.getPlayerId()));
        Club toClub = clubRepository.findById(dto.getToClubId())
                .orElseThrow(() -> new RuntimeException("Club not found: " + dto.getToClubId()));

        transfer.setPlayer(player);
        transfer.setToClub(toClub);

        if (dto.getFromClubId() != null) {
            Club fromClub = clubRepository.findById(dto.getFromClubId())
                    .orElseThrow(() -> new RuntimeException("Club not found: " + dto.getFromClubId()));
            transfer.setFromClub(fromClub);
        }

        // Update the player's current club to the destination club
        player.setClub(toClub);
        playerRepository.save(player);

        return transferMapper.toDto(transferRepository.save(transfer));
    }

    public void delete(Long id) {
        transferRepository.deleteById(id);
    }
}
