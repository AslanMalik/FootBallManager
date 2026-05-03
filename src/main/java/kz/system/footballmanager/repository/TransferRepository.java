package kz.system.footballmanager.repository;

import kz.system.footballmanager.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransferRepository extends JpaRepository<Transfer, Long> {
}
