package com.firstclub.membership.service.impl;

import com.firstclub.membership.dto.BenefitDTO;
import com.firstclub.membership.entity.TierBenefitConfig;
import com.firstclub.membership.enums.TierType;
import com.firstclub.membership.repository.TierBenefitConfigRepository;
import com.firstclub.membership.service.BenefitsService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BenefitsServiceImpl implements BenefitsService {

    private final TierBenefitConfigRepository tierBenefitConfigRepository;

    public BenefitsServiceImpl(TierBenefitConfigRepository tierBenefitConfigRepository) {
        this.tierBenefitConfigRepository = tierBenefitConfigRepository;
    }

    @Override
    public BenefitDTO getBenefitsForTier(TierType tierType) {
        TierBenefitConfig config = tierBenefitConfigRepository.findByTierType(tierType)
                .orElseThrow(() -> new RuntimeException("No benefits configured for tier: " + tierType));
        return mapToDTO(config);
    }

    @Override
    public List<BenefitDTO> getAllBenefits() {
        return tierBenefitConfigRepository.findAll()
                .stream().map(this::mapToDTO).toList();
    }

    private BenefitDTO mapToDTO(TierBenefitConfig config) {
        BenefitDTO dto = new BenefitDTO();
        dto.setTierType(config.getTierType());
        dto.setFreeDelivery(config.getFreeDelivery());
        dto.setDiscountPercent(config.getDiscountPercent());
        dto.setExclusiveDeals(config.getExclusiveDeals());
        dto.setPrioritySupport(config.getPrioritySupport());
        return dto;
    }
}
