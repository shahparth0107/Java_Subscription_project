package com.firstclub.membership.repository;

import com.firstclub.membership.entity.TierConfig;
import com.firstclub.membership.enums.TierType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TierConfigRepository extends JpaRepository<TierConfig, Long> {
    Optional<TierConfig> findByTierType(TierType tierType);
}