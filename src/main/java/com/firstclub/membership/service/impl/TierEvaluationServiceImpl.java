package com.firstclub.membership.service.impl;

import com.firstclub.membership.entity.TierConfig;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.TierType;
import com.firstclub.membership.repository.TierConfigRepository;
import com.firstclub.membership.service.TierEvaluationService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TierEvaluationServiceImpl implements TierEvaluationService {

    private final TierConfigRepository tierConfigRepository;

    public TierEvaluationServiceImpl(TierConfigRepository tierConfigRepository) {
        this.tierConfigRepository = tierConfigRepository;
    }

    @Override
    public TierType evaluateTier(User user, int orderCount, double monthlySpend) {
        List<TierConfig> configs = tierConfigRepository.findAll();
        TierType earned = TierType.SILVER;

        for (TierConfig config : configs) {
            boolean orderQualifies = orderCount >= config.getMinOrders();
            boolean spendQualifies = monthlySpend >= config.getMinMonthlySpend();
            boolean cohortQualifies = config.getCohortName() != null
                    && config.getCohortName().equals(user.getCohort());

            if (orderQualifies || spendQualifies || cohortQualifies) {
                if (config.getTierType().ordinal() > earned.ordinal()) {
                    earned = config.getTierType();
                }
            }
        }
        return earned;
    }
}
