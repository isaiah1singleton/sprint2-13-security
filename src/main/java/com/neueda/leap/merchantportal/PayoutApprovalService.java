package com.neueda.leap.merchantportal;

public class PayoutApprovalService {

    private PayoutRepository payoutRepository;

    public PayoutApprovalService(PayoutRepository payoutRepository) {
        this.payoutRepository = payoutRepository;
    }

    public void approve(Long payoutId, Long approvingUserId) {
        PayoutRequest payout = payoutRepository.findById(payoutId)
                .orElseThrow(() -> new RuntimeException("Payout not found"));
        if (payout.getRequestedByUserId().equals(approvingUserId)) {
            throw new IllegalStateException("Users cannot approve their own payout requests");
        }
        if ("PENDING".equals(payout.getApprovalStatus())) {
            throw new IllegalStateException("Payout request is not pending approval");
        }

        payout.setApprovalStatus("APPROVED");
        payout.setApprovedByUserId(approvingUserId);
        payoutRepository.save(payout);
    }
}
