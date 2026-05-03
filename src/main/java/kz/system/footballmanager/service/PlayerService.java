package kz.system.footballmanager.service;

import kz.system.footballmanager.dto.PlayerDTO;
import kz.system.footballmanager.dto.PlayerFilterDTO;
import kz.system.footballmanager.entity.Club;
import kz.system.footballmanager.entity.Player;
import kz.system.footballmanager.mapper.PlayerMapper;
import kz.system.footballmanager.repository.ClubRepository;
import kz.system.footballmanager.repository.PlayerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final ClubRepository clubRepository;
    private final PlayerMapper playerMapper;

    public PlayerService(PlayerRepository playerRepository,
                         ClubRepository clubRepository,
                         PlayerMapper playerMapper) {
        this.playerRepository = playerRepository;
        this.clubRepository = clubRepository;
        this.playerMapper = playerMapper;
    }

    @Transactional(readOnly = true)
    public Page<PlayerDTO> findAll(PlayerFilterDTO filter, Pageable pageable) {
        return playerRepository.findAll(new PlayerSpecification(filter), pageable)
                .map(playerMapper::toDto);
    }

    @Transactional(readOnly = true)
    public PlayerDTO findById(Long id) {
        return playerRepository.findById(id)
                .map(playerMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Player not found: " + id));
    }

    @Transactional(readOnly = true)
    public Player findEntityById(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found: " + id));
    }

    public PlayerDTO save(PlayerDTO dto) {
        Player player = playerMapper.toEntity(dto);
        resolveClub(player, dto.getClubId());
        return playerMapper.toDto(playerRepository.save(player));
    }

    public PlayerDTO update(Long id, PlayerDTO dto) {
        Player existing = findEntityById(id);
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setPosition(dto.getPosition());
        existing.setAge(dto.getAge());
        existing.setNationality(dto.getNationality());
        existing.setMarketValue(dto.getMarketValue());
        resolveClub(existing, dto.getClubId());
        return playerMapper.toDto(playerRepository.save(existing));
    }

    public void delete(Long id) {
        playerRepository.deleteById(id);
    }

    private void resolveClub(Player player, Long clubId) {
        if (clubId != null) {
            Club club = clubRepository.findById(clubId)
                    .orElseThrow(() -> new RuntimeException("Club not found: " + clubId));
            player.setClub(club);
        } else {
            player.setClub(null);
        }
    }
}
