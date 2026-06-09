package com.firstclub.membership.dto;

import com.firstclub.membership.enums.PlanType;

public class PlanResponse {
    private Long id;
    private PlanType planType;
    private Double price;
    private Integer durationInDays;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public PlanType getPlanType() { return planType; }
    public void setPlanType(PlanType planType) { this.planType = planType; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getDurationInDays() { return durationInDays; }
    public void setDurationInDays(Integer durationInDays) { this.durationInDays = durationInDays; }
}
