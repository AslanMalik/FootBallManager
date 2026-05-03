package kz.system.footballmanager.service;

import kz.system.footballmanager.dto.ClubDTO;
import kz.system.footballmanager.entity.Club;
import kz.system.footballmanager.mapper.ClubMapper;
import kz.system.footballmanager.repository.ClubRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClubService {

    private final ClubRepository clubRepository;
    private final ClubMapper clubMapper;

    public ClubService(ClubRepository clubRepository, ClubMapper clubMapper) {
        this.clubRepository = clubRepository;
        this.clubMapper = clubMapper;
    }

    @Transactional(readOnly = true)
    public List<ClubDTO> findAll() {
        return clubRepository.findAll().stream()
                .map(clubMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClubDTO findById(Long id) {
        return clubRepository.findById(id)
                .map(clubMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Club not found: " + id));
    }

    @Transactional(readOnly = true)
    public Club findEntityById(Long id) {
        return clubRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Club not found: " + id));
    }

    public ClubDTO save(ClubDTO dto) {
        Club club = clubMapper.toEntity(dto);
        return clubMapper.toDto(clubRepository.save(club));
    }

    public ClubDTO update(Long id, ClubDTO dto) {
        Club existing = findEntityById(id);
        existing.setName(dto.getName());
        existing.setCity(dto.getCity());
        existing.setCountry(dto.getCountry());
        existing.setFoundedYear(dto.getFoundedYear());
        existing.setLogoUrl(dto.getLogoUrl());
        return clubMapper.toDto(clubRepository.save(existing));
    }

    public void delete(Long id) {
        clubRepository.deleteById(id);
    }
}
