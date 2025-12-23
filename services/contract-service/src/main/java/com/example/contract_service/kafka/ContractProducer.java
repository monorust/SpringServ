package com.example.contract_service.kafka;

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
public class ContractProducer {

    private final KafkaTemplate<String, ContractConfirmation> kafkaTemplate;

    public void sendContractConfirmation(ContractConfirmation contractConfirmation) {
        log.info("Sending contract confirmation");
        Message<ContractConfirmation> message = MessageBuilder
                .withPayload(contractConfirmation)
                .setHeader(KafkaHeaders.TOPIC, "contract-topic")
                .build();
        kafkaTemplate.send(message);
    }
}
