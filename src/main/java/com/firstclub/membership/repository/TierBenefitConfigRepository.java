package com.firstclub.membership.repository;

import com.firstclub.membership.entity.TierBenefitConfig;
import com.firstclub.membership.enums.TierType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TierBenefitConfigRepository extends JpaRepository<TierBenefitConfig, Long> {
    Optional<TierBenefitConfig> findByTierType(TierType tierType);
}