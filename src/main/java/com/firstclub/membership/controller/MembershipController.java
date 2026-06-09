package com.firstclub.membership.controller;

import com.firstclub.membership.dto.MembershipStatusResponse;
import com.firstclub.membership.dto.SubscribeRequest;
import com.firstclub.membership.enums.TierType;
import com.firstclub.membership.service.MembershipService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/membership")
public class MembershipController {

    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<MembershipStatusResponse> subscribe(@RequestBody SubscribeRequest request) {
        return ResponseEntity.ok(membershipService.subscribe(request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<MembershipStatusResponse> getStatus(@PathVariable Long userId) {
        return ResponseEntity.ok(membershipService.getStatus(userId));
    }

    @PutMapping("/{userId}/upgrade")
    public ResponseEntity<MembershipStatusResponse> upgrade(
            @PathVariable Long userId,
            @RequestParam TierType newTier) {
        return ResponseEntity.ok(membershipService.upgradeTier(userId, newTier));
    }

    @PutMapping("/{userId}/downgrade")
    public ResponseEntity<MembershipStatusResponse> downgrade(
            @PathVariable Long userId,
            @RequestParam TierType newTier) {
        return ResponseEntity.ok(membershipService.downgradeTier(userId, newTier));
    }

    @DeleteMapping("/{userId}/cancel")
    public ResponseEntity<Void> cancel(@PathVariable Long userId) {
        membershipService.cancel(userId);
        return ResponseEntity.noContent().build();
    }
}
