package com.firstclub.membership.dto;

import com.firstclub.membership.enums.TierType;

public class BenefitDTO {
    private TierType tierType;
    private Boolean freeDelivery;
    private Double discountPercent;
    private Boolean exclusiveDeals;
    private Boolean prioritySupport;

    public TierType getTierType() { return tierType; }
    public void setTierType(TierType tierType) { this.tierType = tierType; }
    public Boolean getFreeDelivery() { return freeDelivery; }
    public void setFreeDelivery(Boolean freeDelivery) { this.freeDelivery = freeDelivery; }
    public Double getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(Double discountPercent) { this.discountPercent = discountPercent; }
    public Boolean getExclusiveDeals() { return exclusiveDeals; }
    public void setExclusiveDeals(Boolean exclusiveDeals) { this.exclusiveDeals = exclusiveDeals; }
    public Boolean getPrioritySupport() { return prioritySupport; }
    public void setPrioritySupport(Boolean prioritySupport) { this.prioritySupport = prioritySupport; }
}
