package com.firstclub.membership.entity;

import com.firstclub.membership.enums.TierType;
import jakarta.persistence.*;

@Entity
@Table(name = "tier_config")
public class TierConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, nullable = false)
    private TierType tierType;

    private Integer minOrders;
    private Double minMonthlySpend;
    private String cohortName;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TierType getTierType() { return tierType; }
    public void setTierType(TierType tierType) { this.tierType = tierType; }
    public Integer getMinOrders() { return minOrders; }
    public void setMinOrders(Integer minOrders) { this.minOrders = minOrders; }
    public Double getMinMonthlySpend() { return minMonthlySpend; }
    public void setMinMonthlySpend(Double minMonthlySpend) { this.minMonthlySpend = minMonthlySpend; }
    public String getCohortName() { return cohortName; }
    public void setCohortName(String cohortName) { this.cohortName = cohortName; }
}
