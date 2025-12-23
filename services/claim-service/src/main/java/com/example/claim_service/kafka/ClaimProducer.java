package com.example.claim_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClaimProducer {

    private final KafkaTemplate<String, ClaimConfirmation> kafkaTemplate;

    public void sendClaimConfirmation(ClaimConfirmation claimConfirmation) {
        log.info("Sending claim confirmation");
        Message<ClaimConfirmation> message = MessageBuilder
                .withPayload(claimConfirmation)
                .setHeader(KafkaHeaders.TOPIC, "claim-topic")
                .build();
        kafkaTemplate.send(message);
    }
}
