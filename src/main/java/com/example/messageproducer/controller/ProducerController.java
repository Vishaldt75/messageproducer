package com.example.messageproducer.controller;

import com.example.messageproducer.service.KafkaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
@RequestMapping("/send")
public class ProducerController {
    private final KafkaService kafkaService;
    @Autowired
    public ProducerController(KafkaService kafkaService)
    {
        this.kafkaService=kafkaService;
    }
    @PostMapping("/message")
    public ResponseEntity<Map<String,String>> sendMessage(@RequestBody Map<String, String> payload)
    {
        String message = payload.get("message");
        this.kafkaService.sendMessage(message);
        return new ResponseEntity<>(Map.of("message","Message sent successfully"), HttpStatus.OK);
    }

}
