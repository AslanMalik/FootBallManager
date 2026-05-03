package kz.system.footballmanager.service;

import kz.system.footballmanager.dto.MatchDTO;
import kz.system.footballmanager.entity.Club;
import kz.system.footballmanager.entity.Match;
import kz.system.footballmanager.mapper.MatchMapper;
import kz.system.footballmanager.repository.ClubRepository;
import kz.system.footballmanager.repository.MatchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MatchService {

    private final MatchRepository matchRepository;
    private final ClubRepository clubRepository;
    private final MatchMapper matchMapper;

    public MatchService(MatchRepository matchRepository,
                        ClubRepository clubRepository,
                        MatchMapper matchMapper) {
        this.matchRepository = matchRepository;
        this.clubRepository = clubRepository;
        this.matchMapper = matchMapper;
    }

    @Transactional(readOnly = true)
    public List<MatchDTO> findAll() {
        return matchRepository.findAll().stream()
                .map(matchMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public MatchDTO findById(Long id) {
        return matchRepository.findById(id)
                .map(matchMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Match not found: " + id));
    }

    @Transactional(readOnly = true)
    public Match findEntityById(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found: " + id));
    }

    public MatchDTO save(MatchDTO dto) {
        Match match = matchMapper.toEntity(dto);
        resolveClubs(match, dto);
        return matchMapper.toDto(matchRepository.save(match));
    }

    public MatchDTO update(Long id, MatchDTO dto) {
        Match existing = findEntityById(id);
        existing.setHomeScore(dto.getHomeScore());
        existing.setAwayScore(dto.getAwayScore());
        existing.setMatchDate(dto.getMatchDate());
        existing.setStadium(dto.getStadium());
        resolveClubs(existing, dto);
        return matchMapper.toDto(matchRepository.save(existing));
    }

    public void delete(Long id) {
        matchRepository.deleteById(id);
    }

    private void resolveClubs(Match match, MatchDTO dto) {
        if (dto.getHomeClubId() != null) {
            Club home = clubRepository.findById(dto.getHomeClubId())
                    .orElseThrow(() -> new RuntimeException("Club not found: " + dto.getHomeClubId()));
            match.setHomeClub(home);
        }
        if (dto.getAwayClubId() != null) {
            Club away = clubRepository.findById(dto.getAwayClubId())
                    .orElseThrow(() -> new RuntimeException("Club not found: " + dto.getAwayClubId()));
            match.setAwayClub(away);
        }
    }
}
