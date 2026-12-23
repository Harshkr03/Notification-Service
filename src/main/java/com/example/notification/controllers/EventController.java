package com.example.notification.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notification.producer.KafkaProducerService;

@RestController
@RequestMapping("/notification")
public class EventController {

    private final KafkaProducerService producerService;

    public EventController(
            KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publishEvent(
            @RequestBody String message) {

        producerService.publishEvent(message);

        return ResponseEntity.accepted()
                .body("Event submitted successfully");
    }

}
