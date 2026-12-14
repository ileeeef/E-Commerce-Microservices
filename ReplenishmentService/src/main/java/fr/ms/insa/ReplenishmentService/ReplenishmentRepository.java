package fr.ms.insa.ReplenishmentService;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReplenishmentRepository
        extends JpaRepository<Replenishment, Long> {
}
