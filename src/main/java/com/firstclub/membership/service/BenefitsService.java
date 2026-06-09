package com.firstclub.membership.service;

import com.firstclub.membership.dto.BenefitDTO;
import com.firstclub.membership.enums.TierType;
import java.util.List;

public interface BenefitsService {
    BenefitDTO getBenefitsForTier(TierType tierType);
    List<BenefitDTO> getAllBenefits();
}