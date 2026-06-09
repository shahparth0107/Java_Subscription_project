package com.firstclub.membership.controller;

import com.firstclub.membership.dto.BenefitDTO;
import com.firstclub.membership.dto.PlanResponse;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.service.BenefitsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

    private final MembershipPlanRepository planRepository;
    private final BenefitsService benefitsService;

    public PlanController(MembershipPlanRepository planRepository, BenefitsService benefitsService) {
        this.planRepository = planRepository;
        this.benefitsService = benefitsService;
    }

    @GetMapping
    public ResponseEntity<List<PlanResponse>> getAllPlans() {
        List<PlanResponse> plans = planRepository.findAll()
                .stream().map(this::mapToResponse).toList();
        return ResponseEntity.ok(plans);
    }

    @GetMapping("/benefits")
    public ResponseEntity<List<BenefitDTO>> getAllBenefits() {
        return ResponseEntity.ok(benefitsService.getAllBenefits());
    }

    private PlanResponse mapToResponse(MembershipPlan plan) {
        PlanResponse response = new PlanResponse();
        response.setId(plan.getId());
        response.setPlanType(plan.getPlanType());
        response.setPrice(plan.getPrice());
        response.setDurationInDays(plan.getDurationInDays());
        return response;
    }
}
