package kz.system.footballmanager.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import kz.system.footballmanager.dto.PlayerFilterDTO;
import kz.system.footballmanager.entity.Player;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class PlayerSpecification implements Specification<Player> {

    private final PlayerFilterDTO filter;

    public PlayerSpecification(PlayerFilterDTO filter) {
        this.filter = filter;
    }

    @Override
    public Predicate toPredicate(Root<Player> root, CriteriaQuery<?> query,
                                 CriteriaBuilder cb) {
        List<Predicate> predicates = new ArrayList<>();

        if (filter.getPosition() != null && !filter.getPosition().isBlank()) {
            predicates.add(cb.equal(
                    cb.lower(root.get("position")),
                    filter.getPosition().toLowerCase()));
        }
        if (filter.getClubId() != null) {
            predicates.add(cb.equal(root.get("club").get("id"), filter.getClubId()));
        }
        if (filter.getNationality() != null && !filter.getNationality().isBlank()) {
            predicates.add(cb.like(
                    cb.lower(root.get("nationality")),
                    "%" + filter.getNationality().toLowerCase() + "%"));
        }

        return cb.and(predicates.toArray(new Predicate[0]));
    }
}
