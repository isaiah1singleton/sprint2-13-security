package com.neueda.leap.merchantportal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class MerchantController {

    @Autowired
    private PayoutRepository payoutRepository;

    @GetMapping("/api/payouts/{payoutId}")
    public PayoutRequest getPayout(@PathVariable Long payoutId, @RequestHeader("X-Merchant-Id") Long callerMerchantId) {
        PayoutRequest payout = payoutRepository.findById(payoutId)
                .orElseThrow(() -> new RuntimeException("Payout not found"));

        // treat "not yours" the same as "not found" so IDs can't be enumerated
        if (!payout.getMerchantId().equals(callerMerchantId)) {
            throw new RuntimeException("Payout not found");
        }
        return payout;
    }
}
