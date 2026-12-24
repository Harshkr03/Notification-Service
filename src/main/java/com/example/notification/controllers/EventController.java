package com.example.notification.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notification.producer.KafkaProducerService;
import com.example.notification.services.SseService;

@RestController
@RequestMapping("/notification")
public class EventController {

    private final KafkaProducerService producerService;
    private final SseService sseService;

    public EventController(
            KafkaProducerService producerService,
            SseService sseService) {
        this.producerService = producerService;
        this.sseService = sseService;
    }

    @GetMapping(path = "/events", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribeToEvents() {
        return sseService.subscribe();
    }

    @PostMapping("/publish")
    public ResponseEntity<String> publishEvent(
            @RequestBody String message) {

        producerService.publishEvent(message);

        return ResponseEntity.accepted()
                .body("Event submitted successfully");
    }

}
