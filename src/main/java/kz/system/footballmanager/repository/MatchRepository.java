package kz.system.footballmanager.repository;

import kz.system.footballmanager.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match, Long> {
}
