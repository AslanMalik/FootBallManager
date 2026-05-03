package kz.system.footballmanager;

import kz.system.footballmanager.dto.ClubDTO;
import kz.system.footballmanager.entity.Club;
import kz.system.footballmanager.mapper.ClubMapper;
import kz.system.footballmanager.repository.ClubRepository;
import kz.system.footballmanager.service.ClubService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClubServiceTest {

    @Mock
    private ClubRepository clubRepository;

    @Mock
    private ClubMapper clubMapper;

    @InjectMocks
    private ClubService clubService;

    private Club club;
    private ClubDTO clubDTO;

    @BeforeEach
    void setUp() {
        club = Club.builder().id(1L).name("Real Madrid").city("Madrid").country("Spain")
                .foundedYear(1902).build();
        clubDTO = new ClubDTO();
        clubDTO.setId(1L);
        clubDTO.setName("Real Madrid");
        clubDTO.setCity("Madrid");
        clubDTO.setCountry("Spain");
        clubDTO.setFoundedYear(1902);
    }

    @Test
    void findAll_returnsListOfDTOs() {
        when(clubRepository.findAll()).thenReturn(List.of(club));
        when(clubMapper.toDto(club)).thenReturn(clubDTO);

        List<ClubDTO> result = clubService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Real Madrid");
        verify(clubRepository).findAll();
    }

    @Test
    void findById_existingId_returnsDTO() {
        when(clubRepository.findById(1L)).thenReturn(Optional.of(club));
        when(clubMapper.toDto(club)).thenReturn(clubDTO);

        ClubDTO result = clubService.findById(1L);

        assertThat(result.getName()).isEqualTo("Real Madrid");
    }

    @Test
    void findById_missingId_throwsException() {
        when(clubRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> clubService.findById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Club not found");
    }

    @Test
    void save_persistsAndReturnsDTO() {
        when(clubMapper.toEntity(clubDTO)).thenReturn(club);
        when(clubRepository.save(club)).thenReturn(club);
        when(clubMapper.toDto(club)).thenReturn(clubDTO);

        ClubDTO result = clubService.save(clubDTO);

        assertThat(result.getName()).isEqualTo("Real Madrid");
        verify(clubRepository).save(club);
    }

    @Test
    void update_existingClub_updatesFields() {
        ClubDTO updated = new ClubDTO();
        updated.setName("FC Barcelona");
        updated.setCity("Barcelona");
        updated.setCountry("Spain");
        updated.setFoundedYear(1899);

        when(clubRepository.findById(1L)).thenReturn(Optional.of(club));
        when(clubRepository.save(any(Club.class))).thenReturn(club);
        when(clubMapper.toDto(any(Club.class))).thenReturn(updated);

        ClubDTO result = clubService.update(1L, updated);

        assertThat(result.getName()).isEqualTo("FC Barcelona");
        verify(clubRepository).save(club);
    }

    @Test
    void delete_callsRepository() {
        doNothing().when(clubRepository).deleteById(1L);

        clubService.delete(1L);

        verify(clubRepository).deleteById(1L);
    }
}
