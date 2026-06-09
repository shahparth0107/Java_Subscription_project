package com.firstclub.membership.service.impl;

import com.firstclub.membership.dto.BenefitDTO;
import com.firstclub.membership.dto.MembershipStatusResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.entity.MembershipPlan;
import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.entity.User;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.enums.TierType;
import com.firstclub.membership.exception.MembershipNotFoundException;
import com.firstclub.membership.repository.MembershipPlanRepository;
import com.firstclub.membership.repository.SubscriptionRepository;
import com.firstclub.membership.repository.UserRepository;
import com.firstclub.membership.service.BenefitsService;
import com.firstclub.membership.service.MembershipService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class MembershipServiceImpl implements MembershipService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final MembershipPlanRepository planRepository;
    private final BenefitsService benefitsService;

    public MembershipServiceImpl(SubscriptionRepository subscriptionRepository,
                                  UserRepository userRepository,
                                  MembershipPlanRepository planRepository,
                                  BenefitsService benefitsService) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
        this.planRepository = planRepository;
        this.benefitsService = benefitsService;
    }

    @Override
    @Transactional
    public MembershipStatusResponse subscribe(SubscribeRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new MembershipNotFoundException("User not found: " + request.getUserId()));

        subscriptionRepository.findByUserIdAndStatus(user.getId(), SubscriptionStatus.ACTIVE)
                .ifPresent(s -> { throw new IllegalStateException("User already has an active subscription"); });

        MembershipPlan plan = planRepository.findByPlanType(request.getPlanType())
                .orElseThrow(() -> new MembershipNotFoundException("Plan not found: " + request.getPlanType()));

        Subscription subscription = new Subscription();
        subscription.setUser(user);
        subscription.setPlan(plan);
        subscription.setTierType(request.getTierType());
        subscription.setStatus(SubscriptionStatus.ACTIVE);
        subscription.setStartDate(LocalDateTime.now());
        subscription.setExpiryDate(LocalDateTime.now().plusDays(plan.getDurationInDays()));

        subscriptionRepository.save(subscription);
        return buildResponse(subscription);
    }

    @Override
    public MembershipStatusResponse getStatus(Long userId) {
        Subscription subscription = subscriptionRepository
                .findByUserIdAndStatus(userId, SubscriptionStatus.ACTIVE)
                .orElseThrow(() -> new MembershipNotFoundException("No active subscription for user: " + userId));
        return buildResponse(subscription);
    }

    @Override
    @Transactional
    public MembershipStatusResponse upgradeTier(Long userId, TierType newTier) {
        Subscription subscription = subscriptionRepository
                .findByUserIdAndStatus(userId, SubscriptionStatus.ACTIVE)
                .orElseThrow(() -> new MembershipNotFoundException("No active subscription for user: " + userId));

        if (newTier.ordinal() <= subscription.getTierType().ordinal()) {
            throw new IllegalStateException("New tier must be higher than current tier");
        }
        subscription.setTierType(newTier);
        subscriptionRepository.save(subscription);
        return buildResponse(subscription);
    }

    @Override
    @Transactional
    public MembershipStatusResponse downgradeTier(Long userId, TierType newTier) {
        Subscription subscription = subscriptionRepository
                .findByUserIdAndStatus(userId, SubscriptionStatus.ACTIVE)
                .orElseThrow(() -> new MembershipNotFoundException("No active subscription for user: " + userId));

        if (newTier.ordinal() >= subscription.getTierType().ordinal()) {
            throw new IllegalStateException("New tier must be lower than current tier");
        }
        subscription.setTierType(newTier);
        subscriptionRepository.save(subscription);
        return buildResponse(subscription);
    }

    @Override
    @Transactional
    public void cancel(Long userId) {
        Subscription subscription = subscriptionRepository
                .findByUserIdAndStatus(userId, SubscriptionStatus.ACTIVE)
                .orElseThrow(() -> new MembershipNotFoundException("No active subscription for user: " + userId));
        subscription.setStatus(SubscriptionStatus.CANCELLED);
        subscriptionRepository.save(subscription);
    }

    private MembershipStatusResponse buildResponse(Subscription subscription) {
        MembershipStatusResponse response = new MembershipStatusResponse();
        response.setSubscriptionId(subscription.getId());
        response.setUserId(subscription.getUser().getId());
        response.setPlanType(subscription.getPlan().getPlanType());
        response.setTierType(subscription.getTierType());
        response.setStatus(subscription.getStatus());
        response.setStartDate(subscription.getStartDate());
        response.setExpiryDate(subscription.getExpiryDate());
        BenefitDTO benefits = benefitsService.getBenefitsForTier(subscription.getTierType());
        response.setBenefits(benefits);
        return response;
    }
}
