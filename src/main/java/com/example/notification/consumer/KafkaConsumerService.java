package com.example.notification.consumer;

import tools.jackson.databind.ObjectMapper;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.notification.model.MailEvent;
import com.example.notification.services.EmailService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final ObjectMapper objectMapper;
    private final EmailService emailService;

    @KafkaListener(
        topics = "${app.kafka.topic}",
        groupId = "${spring.kafka.consumer.group-id}"
    )
    public void consumeEvent(String message) {
        MailEvent event = objectMapper.readValue(message, MailEvent.class);
        emailService.sendEmail(
            event.getReceiver(),
            event.getSubject(),
            event.getBody()
        );
    }
}
