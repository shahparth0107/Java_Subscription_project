package com.firstclub.membership.service;

import com.firstclub.membership.dto.MembershipStatusResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.enums.TierType;

public interface MembershipService {
    MembershipStatusResponse subscribe(SubscribeRequest request);
    MembershipStatusResponse getStatus(Long userId);
    MembershipStatusResponse upgradeTier(Long userId, TierType newTier);
    MembershipStatusResponse downgradeTier(Long userId, TierType newTier);
    void cancel(Long userId);
}