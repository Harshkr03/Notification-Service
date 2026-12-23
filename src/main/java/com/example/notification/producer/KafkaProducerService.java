package com.example.notification.producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${app.kafka.topic}")
    private String topicName;

    public KafkaProducerService(
        KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishEvent(String message) {
        kafkaTemplate.send(topicName, message)
                     .whenComplete((result, exception) -> {

                    if (exception == null) {
                        System.out.println(
                            "Event produced successfully: " + message
                        );
                    } else {
                        System.err.println(
                            "Failed to produce event: " + exception
                        );
                    }
                });
    }

}
