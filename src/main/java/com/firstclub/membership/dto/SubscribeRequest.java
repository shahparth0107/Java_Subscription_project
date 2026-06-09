package com.firstclub.membership.dto;

import com.firstclub.membership.enums.PlanType;
import com.firstclub.membership.enums.TierType;

public class SubscribeRequest {
    private Long userId;
    private PlanType planType;
    private TierType tierType;

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public PlanType getPlanType() { return planType; }
    public void setPlanType(PlanType planType) { this.planType = planType; }
    public TierType getTierType() { return tierType; }
    public void setTierType(TierType tierType) { this.tierType = tierType; }
}
