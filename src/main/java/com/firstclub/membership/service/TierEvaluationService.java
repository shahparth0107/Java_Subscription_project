package com.firstclub.membership.service;

import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.TierType;

public interface TierEvaluationService {
    TierType evaluateTier(User user, int orderCount, double monthlySpend);
}
