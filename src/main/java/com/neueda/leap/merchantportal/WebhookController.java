package com.neueda.leap.merchantportal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@RestController
public class WebhookController {

    @Value("${payment.webhook.secret}")
    private String webhookSecret;

    @PostMapping("/api/webhooks/payment-status")
    public void handlePaymentStatusWebhook(
            @RequestBody PaymentStatusEvent event,
            @RequestHeader("X-Webhook-Secret") String suppliedSecret) {
        if (!MessageDigest.isEqual(webhookSecret.getBytes(StandardCharsets.UTF_8),
                suppliedSecret.getBytes(StandardCharsets.UTF_8))) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid webhook secret");
        }
        payoutStatusUpdater.markSettled(event.getPayoutId(), event.getStatus());
    }

    private PayoutStatusUpdater payoutStatusUpdater;
}
