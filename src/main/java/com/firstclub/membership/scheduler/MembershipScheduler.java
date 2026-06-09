package com.firstclub.membership.scheduler;

import com.firstclub.membership.entity.Subscription;
import com.firstclub.membership.enums.SubscriptionStatus;
import com.firstclub.membership.repository.SubscriptionRepository;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Component
@EnableScheduling
public class MembershipScheduler {

    private final SubscriptionRepository subscriptionRepository;

    public MembershipScheduler(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void markExpiredSubscriptions() {
        List<Subscription> active = subscriptionRepository.findAllByStatus(SubscriptionStatus.ACTIVE);
        int count = 0;
        for (Subscription s : active) {
            if (s.getExpiryDate().isBefore(LocalDateTime.now())) {
                s.setStatus(SubscriptionStatus.EXPIRED);
                subscriptionRepository.save(s);
                count++;
            }
        }
        System.out.println("Marked " + count + " subscriptions as expired");
    }
}
