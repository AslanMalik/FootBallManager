package kz.system.footballmanager;

import kz.system.footballmanager.dto.PlayerDTO;
import kz.system.footballmanager.dto.PlayerFilterDTO;
import kz.system.footballmanager.entity.Club;
import kz.system.footballmanager.entity.Player;
import kz.system.footballmanager.mapper.PlayerMapper;
import kz.system.footballmanager.repository.ClubRepository;
import kz.system.footballmanager.repository.PlayerRepository;
import kz.system.footballmanager.service.PlayerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlayerServiceTest {

    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private ClubRepository clubRepository;

    @Mock
    private PlayerMapper playerMapper;

    @InjectMocks
    private PlayerService playerService;

    private Player player;
    private PlayerDTO playerDTO;
    private Club club;

    @BeforeEach
    void setUp() {
        club = Club.builder().id(1L).name("Real Madrid").build();
        player = Player.builder()
                .id(1L).firstName("Cristiano").lastName("Ronaldo")
                .position("Forward").age(39).nationality("Portuguese")
                .marketValue(20_000_000.0).club(club).build();
        playerDTO = new PlayerDTO();
        playerDTO.setId(1L);
        playerDTO.setFirstName("Cristiano");
        playerDTO.setLastName("Ronaldo");
        playerDTO.setPosition("Forward");
        playerDTO.setAge(39);
        playerDTO.setNationality("Portuguese");
        playerDTO.setMarketValue(20_000_000.0);
        playerDTO.setClubId(1L);
        playerDTO.setClubName("Real Madrid");
    }

    @Test
    @SuppressWarnings("unchecked")
    void findAll_returnsPage() {
        Page<Player> page = new PageImpl<>(List.of(player));
        when(playerRepository.findAll(any(Specification.class), any(PageRequest.class))).thenReturn(page);
        when(playerMapper.toDto(player)).thenReturn(playerDTO);

        Page<PlayerDTO> result = playerService.findAll(new PlayerFilterDTO(), PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getLastName()).isEqualTo("Ronaldo");
    }

    @Test
    void findById_existingId_returnsDTO() {
        when(playerRepository.findById(1L)).thenReturn(Optional.of(player));
        when(playerMapper.toDto(player)).thenReturn(playerDTO);

        PlayerDTO result = playerService.findById(1L);

        assertThat(result.getFirstName()).isEqualTo("Cristiano");
    }

    @Test
    void findById_missingId_throwsException() {
        when(playerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> playerService.findById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Player not found");
    }

    @Test
    void save_withClub_setsClubAndPersists() {
        when(playerMapper.toEntity(playerDTO)).thenReturn(player);
        when(clubRepository.findById(1L)).thenReturn(Optional.of(club));
        when(playerRepository.save(player)).thenReturn(player);
        when(playerMapper.toDto(player)).thenReturn(playerDTO);

        PlayerDTO result = playerService.save(playerDTO);

        assertThat(result.getClubName()).isEqualTo("Real Madrid");
        verify(playerRepository).save(player);
    }

    @Test
    void delete_callsRepository() {
        doNothing().when(playerRepository).deleteById(1L);

        playerService.delete(1L);

        verify(playerRepository).deleteById(1L);
    }

    @Test
    void update_existingPlayer_updatesFields() {
        PlayerDTO updated = new PlayerDTO();
        updated.setFirstName("Lionel");
        updated.setLastName("Messi");
        updated.setPosition("Forward");
        updated.setAge(37);
        updated.setNationality("Argentine");
        updated.setMarketValue(35_000_000.0);
        updated.setClubId(1L);

        when(playerRepository.findById(1L)).thenReturn(Optional.of(player));
        when(clubRepository.findById(1L)).thenReturn(Optional.of(club));
        when(playerRepository.save(player)).thenReturn(player);
        when(playerMapper.toDto(player)).thenReturn(updated);

        PlayerDTO result = playerService.update(1L, updated);

        assertThat(result.getFirstName()).isEqualTo("Lionel");
        verify(playerRepository).save(player);
    }
}
